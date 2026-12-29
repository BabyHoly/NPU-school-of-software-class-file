#include <cuda_runtime.h>
#include <stdio.h>
#include <stdlib.h>
#include <omp.h>

#define CHECK(call) { \
    const cudaError_t error = call; \
    if (error != cudaSuccess) { \
        printf("Error: %s:%d, ", __FILE__, __LINE__); \
        printf("code:%d, reason: %s\n", error, cudaGetErrorString(error)); \
        exit(1); \
    } \
}

// Kernel 1
__global__ void matMultCUDAKernel1(float* A, float* B, float* C, int N) {
    int row = blockIdx.y * blockDim.y + threadIdx.y;
    int col = blockIdx.x * blockDim.x + threadIdx.x;

    if (row < N && col < N) {
        float sum = 0.0f;
        for (int i = 0; i < N; ++i)
            sum += A[row * N + i] * B[i * N + col];
        C[row * N + col] = sum;
    }
}

// Kernel 2
__global__ void matMultCUDAKernel2(float* A, float* B, float* C, int N) {
    extern __shared__ float sharedMem[];
    float* As = sharedMem;
    float* Bs = &sharedMem[blockDim.x * blockDim.y];

    int bx = blockIdx.x, by = blockIdx.y;
    int tx = threadIdx.x, ty = threadIdx.y;
    int row = by * blockDim.y + ty;
    int col = bx * blockDim.x + tx;

    float sum = 0.0f;
    for (int m = 0; m < (N / blockDim.x); ++m) {
        if (row < N && m * blockDim.x + tx < N)
            As[ty * blockDim.x + tx] = A[row * N + m * blockDim.x + tx];
        else
            As[ty * blockDim.x + tx] = 0.0f;

        if (col < N && m * blockDim.y + ty < N)
            Bs[ty * blockDim.x + tx] = B[(m * blockDim.y + ty) * N + col];
        else
            Bs[ty * blockDim.x + tx] = 0.0f;

        __syncthreads();

        for (int k = 0; k < blockDim.x; ++k)
            sum += As[ty * blockDim.x + k] * Bs[k * blockDim.x + tx];

        __syncthreads();
    }

    if (row < N && col < N)
        C[row * N + col] = sum;
}

void matMultCPU(float* A, float* B, float* C, int N, int num_threads) {
    #pragma omp parallel for num_threads(num_threads)
    for (int i = 0; i < N; ++i)
        for (int j = 0; j < N; ++j) {
            float sum = 0.0f;
            for (int k = 0; k < N; ++k)
                sum += A[i * N + k] * B[k * N + j];
            C[i * N + j] = sum;
        }
}

int main(int argc, char** argv) {
    const char* kernel_name = argv[1];
    int N = atoi(argv[2]);
    size_t bytes = N * N * sizeof(float);
    float *host_A = (float*)malloc(bytes);
    float *host_B = (float*)malloc(bytes);
    float *host_C = (float*)malloc(bytes);

    for (int i = 0; i < N * N; ++i) {
        host_A[i] = static_cast<float>(rand()) / RAND_MAX;
        host_B[i] = static_cast<float>(rand()) / RAND_MAX;
    }

    float elapsed_time;
    cudaEvent_t start, stop;
    CHECK(cudaEventCreate(&start));
    CHECK(cudaEventCreate(&stop));

    if (strcmp(kernel_name, "cpu") == 0) {
        int num_threads = (argc == 4) ? atoi(argv[3]) : 1;
        cudaEventRecord(start);
        matMultCPU(host_A, host_B, host_C, N, num_threads);
        cudaEventRecord(stop);
        cudaEventSynchronize(stop);
        cudaEventElapsedTime(&elapsed_time, start, stop);
    } else {
        float *dev_A, *dev_B, *dev_C;
        CHECK(cudaMalloc((void**)&dev_A, bytes));
        CHECK(cudaMalloc((void**)&dev_B, bytes));
        CHECK(cudaMalloc((void**)&dev_C, bytes));

        CHECK(cudaMemcpy(dev_A, host_A, bytes, cudaMemcpyHostToDevice));
        CHECK(cudaMemcpy(dev_B, host_B, bytes, cudaMemcpyHostToDevice));

        dim3 threadsPerBlock(32, 32);
        dim3 blocksPerGrid((N + threadsPerBlock.x - 1) / threadsPerBlock.x,
                           (N + threadsPerBlock.y - 1) / threadsPerBlock.y);

        cudaEventRecord(start);
        if (strcmp(kernel_name, "matMultCUDAKernel1") == 0) {
            matMultCUDAKernel1<<<blocksPerGrid, threadsPerBlock>>>(dev_A, dev_B, dev_C, N);
        } else if (strcmp(kernel_name, "matMultCUDAKernel2") == 0) {
            int blockSize = (argc == 4) ? atoi(argv[3]) : 32;
            dim3 threadsPerBlock(blockSize, blockSize);
            dim3 blocksPerGrid((N + blockSize - 1) / blockSize, (N + blockSize - 1) / blockSize);
            matMultCUDAKernel2<<<blocksPerGrid, threadsPerBlock, 2 * blockSize * blockSize * sizeof(float)>>>(dev_A, dev_B, dev_C, N);
        }
        cudaEventRecord(stop);
        cudaDeviceSynchronize();
        cudaEventElapsedTime(&elapsed_time, start, stop);

        CHECK(cudaMemcpy(host_C, dev_C, bytes, cudaMemcpyDeviceToHost));

        CHECK(cudaFree(dev_A));
        CHECK(cudaFree(dev_B));
        CHECK(cudaFree(dev_C));
    }

    printf("Execution time: %.3f ms\n", elapsed_time);

    free(host_A);
    free(host_B);
    free(host_C);
    cudaEventDestroy(start);
    cudaEventDestroy(stop);

    return 0;
}