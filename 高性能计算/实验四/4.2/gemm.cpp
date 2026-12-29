#include <math.h>
#include <stdio.h>
#include <stdlib.h>
#include <sys/time.h>
#include <iostream>
#include <mpi.h>
using namespace std;

void generateMatrix(int rows, int cols, float *&matrix) {
    matrix = new float[rows * cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            matrix[i * cols + j] = 1.0;
        }
    }
}

void openmpMatrixMultiply(int m, int n, int k, float *&leftMatrix, float *&rightMatrix, float *&resultMatrix) {
    #pragma omp parallel for collapse(2)
    for (int row = 0; row < m; row++) {
        for (int col = 0; col < k; col++) {
            resultMatrix[row * k + col] = 0.0;
            for (int i = 0; i < n; i++) {
                resultMatrix[row * k + col] += leftMatrix[row * n + i] * rightMatrix[col * n + i];
            }
        }
    }
}

void mpiMatrixMultiply(int m, int n, int k, float *&leftMatrix, float *&rightMatrix, float *&resultMatrix, int rank, int worldSize) {
    int rowBlock = sqrt(worldSize);
    if (rowBlock * rowBlock > worldSize) rowBlock -= 1;
    int colBlock = rowBlock;
    int rowStride = m / rowBlock;
    int colStride = k / colBlock;
    worldSize = rowBlock * colBlock;

    float *resultBuffer;
    if (rank == 0) {
        float *transposedMatrix = new float[k * n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < k; c++) {
                transposedMatrix[c * n + r] = rightMatrix[r * k + c];
            }
        }
        for (int r = 0; r < k; r++) {
            for (int c = 0; c < n; c++) {
                rightMatrix[r * n + c] = transposedMatrix[r * n + c];
            }
        }
        delete[] transposedMatrix;

        MPI_Request sendRequests[2 * worldSize];
        MPI_Status statuses[2 * worldSize];
        int requestIndex = 0;
        for (int rowB = 0; rowB < rowBlock; rowB++) {
            for (int colB = 0; colB < colBlock; colB++) {
                int sendTo = rowB * colBlock + colB;
                if (sendTo == 0) continue;
                int rowStart = rowB * rowStride;
                int colStart = colB * colStride;
                int rowEnd = (rowB + 1) * rowStride;
                int colEnd = (colB + 1) * colStride;
                if (rowB == rowBlock - 1) rowEnd = m;
                if (colB == colBlock - 1) colEnd = k;
                int rowSize = rowEnd - rowStart;
                int colSize = colEnd - colStart;
                MPI_Isend(&leftMatrix[rowStart * n], rowSize * n, MPI_FLOAT, sendTo, 0, MPI_COMM_WORLD, &sendRequests[requestIndex++]);
                MPI_Isend(&rightMatrix[colStart * n], colSize * n, MPI_FLOAT, sendTo, 1, MPI_COMM_WORLD, &sendRequests[requestIndex++]);
            }
        }
        MPI_Waitall(requestIndex, sendRequests, statuses);
        resultBuffer = new float[m * k];
    } else {
        if (rank < worldSize) {
            int rowB = rank / colBlock;
            int colB = rank % colBlock;
            int rowStart = rowB * rowStride;
            int colStart = colB * colStride;
            int rowEnd = (rowB + 1) * rowStride;
            int colEnd = (colB + 1) * colStride;
            if (rowB == rowBlock - 1) rowEnd = m;
            if (colB == colBlock - 1) colEnd = k;
            int rowSize = rowEnd - rowStart;
            int colSize = colEnd - colStart;
            float *localLeftMatrix = new float[rowSize * n];
            float *localRightMatrix = new float[colSize * n];
            MPI_Recv(localLeftMatrix, rowSize * n, MPI_FLOAT, 0, 0, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
            MPI_Recv(localRightMatrix, colSize * n, MPI_FLOAT, 0, 1, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
            float *localResultMatrix = new float[rowSize * colSize];
            openmpMatrixMultiply(rowSize, n, colSize, localLeftMatrix, localRightMatrix, localResultMatrix);

            MPI_Send(localResultMatrix, rowSize * colSize, MPI_FLOAT, 0, 2, MPI_COMM_WORLD);

            delete[] localLeftMatrix;
            delete[] localRightMatrix;
            delete[] localResultMatrix;
        }
    }

    if (rank == 0) {
        MPI_Request recvRequests[worldSize];
        MPI_Status statuses[worldSize];
        int requestIndex = 0;
        for (int rowB = 0; rowB < rowBlock; rowB++) {
            for (int colB = 0; colB < colBlock; colB++) {
                int recvFrom = rowB * colBlock + colB;
                if (recvFrom == 0) continue;
                int rowStart = rowB * rowStride;
                int colStart = colB * colStride;
                int rowEnd = (rowB + 1) * rowStride;
                int colEnd = (colB + 1) * colStride;
                if (rowB == rowBlock - 1) rowEnd = m;
                if (colB == colBlock - 1) colEnd = k;
                int rowSize = rowEnd - rowStart;
                int colSize = colEnd - colStart;
                MPI_Irecv(&resultBuffer[rowStart * k + colStart], rowSize * colSize, MPI_FLOAT, recvFrom, 2, MPI_COMM_WORLD, &recvRequests[requestIndex++]);
            }
        }
        MPI_Waitall(requestIndex, recvRequests, statuses);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < k; j++) {
                resultMatrix[i * k + j] = resultBuffer[i * k + j];
            }
        }

        delete[] resultBuffer;
    }

    MPI_Barrier(MPI_COMM_WORLD);
}

int main(int argc, char *argv[]) {
    if (argc != 4) {
        cout << "Usage: " << argv[0] << " M N K\n";
        exit(-1);
    }

    int rank, worldSize;
    MPI_Init(&argc, &argv);
    MPI_Comm_size(MPI_COMM_WORLD, &worldSize);
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    int m = atoi(argv[1]);
    int n = atoi(argv[2]);
    int k = atoi(argv[3]);

    float *leftMatrix, *rightMatrix, *resultMatrix;
    struct timeval start, stop;

    if (rank == 0) {
        generateMatrix(m, n, leftMatrix);
        generateMatrix(n, k, rightMatrix);
        generateMatrix(m, k, resultMatrix);
    }

    gettimeofday(&start, NULL);

    mpiMatrixMultiply(m, n, k, leftMatrix, rightMatrix, resultMatrix, rank, worldSize);

    gettimeofday(&stop, NULL);

    if (rank == 0) {
        cout << "mpi matmul: " << (stop.tv_sec - start.tv_sec) * 1000.0 + (stop.tv_usec - start.tv_usec) / 1000.0 << " ms" << endl;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < k; j++) {
                if (int(resultMatrix[i * k + j]) != n) {
                    cout << resultMatrix[i * k + j] << " error\n";
                    exit(-1);
                }
            }
        }
        delete[] leftMatrix;
        delete[] rightMatrix;
        delete[] resultMatrix;
    }

    MPI_Finalize();
    return 0;
}

