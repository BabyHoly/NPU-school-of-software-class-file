#include <mpi.h>
#include <omp.h>
#include <iostream>
#include <cmath>
#include <vector>
#include <sys/time.h>

using namespace std;

void initializeRandomMatrix(int rows, int cols, float* matrix) {
    for (int i = 0; i < rows * cols; ++i)
        matrix[i] = static_cast<float>(rand()) / RAND_MAX;
}

void performOpenMPSGEMM(int m, int n, int k, const float* leftMatrix, const float* rightMatrix, float* resultMatrix) {
    #pragma omp parallel for collapse(2)
    for (int row = 0; row < m; ++row) {
        for (int col = 0; col < k; ++col) {
            float sum = 0.0f;
            for (int i = 0; i < n; ++i) {
                sum += leftMatrix[row * n + i] * rightMatrix[col * n + i];
            }
            resultMatrix[row * k + col] = sum;
        }
    }
}

void performMPISGEMM(int numRows, int numColsA, int numColsB, 
                     float* leftMatrix, float* rightMatrix, float* resultMatrix, 
                     int rank, int worldSize) {
    int blockSize = sqrt(worldSize);
    if (blockSize * blockSize > worldSize) blockSize -= 1;
    int blockRows = blockSize;
    int blockCols = blockSize;
    worldSize = blockRows * blockCols;

    int rowStride = numRows / blockRows;
    int colStride = numColsB / blockCols;

    if (rank == 0) {
        float* transposedRightMatrix = new float[numColsB * numColsA];
        for (int r = 0; r < numColsA; ++r) {
            for (int c = 0; c < numColsB; ++c) {
                transposedRightMatrix[c * numColsA + r] = rightMatrix[r * numColsB + c];
            }
        }
        for (int r = 0; r < numColsB; ++r) {
            for (int c = 0; c < numColsA; ++c) {
                rightMatrix[r * numColsA + c] = transposedRightMatrix[r * numColsA + c];
            }
        }
        delete[] transposedRightMatrix;

        MPI_Request sendRequests[2 * worldSize];
        MPI_Status statuses[2 * worldSize];
        int requestIndex = 0;
        for (int rowBlock = 0; rowBlock < blockRows; ++rowBlock) {
            for (int colBlock = 0; colBlock < blockCols; ++colBlock) {
                int destRank = rowBlock * blockCols + colBlock;
                if (destRank == 0) continue;
                int rowStart = rowBlock * rowStride;
                int colStart = colBlock * colStride;
                int rowEnd = (rowBlock == blockRows - 1) ? numRows : (rowBlock + 1) * rowStride;
                int colEnd = (colBlock == blockCols - 1) ? numColsB : (colBlock + 1) * colStride;

                int rowSize = rowEnd - rowStart;
                int colSize = colEnd - colStart;

                MPI_Isend(&leftMatrix[rowStart * numColsA], rowSize * numColsA, MPI_FLOAT, destRank, 0, MPI_COMM_WORLD, &sendRequests[requestIndex++]);
                MPI_Isend(&rightMatrix[colStart * numColsA], colSize * numColsA, MPI_FLOAT, destRank, 1, MPI_COMM_WORLD, &sendRequests[requestIndex++]);
            }
        }
        MPI_Waitall(requestIndex, sendRequests, statuses);

        resultMatrix = new float[numRows * numColsB];
    } else {
        if (rank < worldSize) {
            int rowBlock = rank / blockCols;
            int colBlock = rank % blockCols;
            int rowStart = rowBlock * rowStride;
            int colStart = colBlock * colStride;
            int rowEnd = (rowBlock == blockRows - 1) ? numRows : (rowBlock + 1) * rowStride;
            int colEnd = (colBlock == blockCols - 1) ? numColsB : (colBlock + 1) * colStride;

            int rowSize = rowEnd - rowStart;
            int colSize = colEnd - colStart;

            float* subLeftMatrix = new float[rowSize * numColsA];
            float* subRightMatrix = new float[colSize * numColsA];

            MPI_Request recvRequests[2];
            MPI_Irecv(subLeftMatrix, rowSize * numColsA, MPI_FLOAT, 0, 0, MPI_COMM_WORLD, &recvRequests[0]);
            MPI_Irecv(subRightMatrix, colSize * numColsA, MPI_FLOAT, 0, 1, MPI_COMM_WORLD, &recvRequests[1]);

            MPI_Waitall(2, recvRequests, MPI_STATUSES_IGNORE);

            float* subResultMatrix = new float[rowSize * colSize];
            performOpenMPSGEMM(rowSize, numColsA, colSize, subLeftMatrix, subRightMatrix, subResultMatrix);

            if (rank != 0) {
                MPI_Send(subResultMatrix, rowSize * colSize, MPI_FLOAT, 0, 2, MPI_COMM_WORLD);
            }

            delete[] subLeftMatrix;
            delete[] subRightMatrix;
            delete[] subResultMatrix;
        }
    }

    MPI_Barrier(MPI_COMM_WORLD);

    if (rank == 0) {
        MPI_Request recvRequests[worldSize];
        MPI_Status statuses[worldSize];
        int requestIndex = 0;

        for (int rowBlock = 0; rowBlock < blockRows; ++rowBlock) {
            for (int colBlock = 0; colBlock < blockCols; ++colBlock) {
                int srcRank = rowBlock * blockCols + colBlock;
                if (srcRank == 0) continue;
                int rowStart = rowBlock * rowStride;
                int colStart = colBlock * colStride;
                int rowEnd = (rowBlock == blockRows - 1) ? numRows : (rowBlock + 1) * rowStride;
                int colEnd = (colBlock == blockCols - 1) ? numColsB : (colBlock + 1) * colStride;

                int rowSize = rowEnd - rowStart;
                int colSize = colEnd - colStart;

                MPI_Irecv(&resultMatrix[rowStart * numColsB + colStart], rowSize * colSize, MPI_FLOAT, srcRank, 2, MPI_COMM_WORLD, &recvRequests[requestIndex++]);
            }
        }
        MPI_Waitall(requestIndex, recvRequests, statuses);
    }
}

int main(int argc, char* argv[]) {
    if (argc != 4) {
        cout << "Usage: " << argv[0] << " M N K\n";
        exit(-1);
    }

    int rank, worldSize;
    MPI_Init(&argc, &argv);
    MPI_Comm_size(MPI_COMM_WORLD, &worldSize);
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    int matrixRows = atoi(argv[1]);
    int matrixColsA = atoi(argv[2]);
    int matrixColsB = atoi(argv[3]);

    float* leftMatrix = nullptr;
    float* rightMatrix = nullptr;
    float* resultMatrix = nullptr;

    struct timeval startTime, endTime;
    gettimeofday(&startTime, NULL);

    if (rank == 0) {
        leftMatrix = new float[matrixRows * matrixColsA];
        rightMatrix = new float[matrixColsA * matrixColsB];
        resultMatrix = new float[matrixRows * matrixColsB];
        initializeRandomMatrix(matrixRows, matrixColsA, leftMatrix);
        initializeRandomMatrix(matrixColsA, matrixColsB, rightMatrix);
    }

    performMPISGEMM(matrixRows, matrixColsA, matrixColsB, leftMatrix, rightMatrix, resultMatrix, rank, worldSize);

    gettimeofday(&endTime, NULL);

    if (rank == 0) {
        double elapsedTime = (endTime.tv_sec - startTime.tv_sec) * 1000.0 + (endTime.tv_usec - startTime.tv_usec) / 1000.0;
        cout << "Optimized MPI-OpenMP matmul: " << elapsedTime << " ms" << endl;

        bool errorFound = false;
        for (int i = 0; i < matrixRows; ++i) {
            for (int j = 0; j < matrixColsB; ++j) {
                if (fabs(resultMatrix[i * matrixColsB + j] - matrixColsA) > 1e-6) {
                    cout << "Error at [" << i << "][" << j << "]: " << resultMatrix[i * matrixColsB + j] << endl;
                    errorFound = true;
                }
            }
        }
        if (!errorFound) {
            cout << "All results are correct." << endl;
        }

        delete[] leftMatrix;
        delete[] rightMatrix;
        delete[] resultMatrix;
    }

    MPI_Finalize();
    return 0;
}
