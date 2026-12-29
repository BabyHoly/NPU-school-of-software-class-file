#include <stdio.h>
#include <cuda_runtime.h>

#define cudaCheckError() { \
  cudaError_t err = cudaGetLastError(); \
  if (err != cudaSuccess) { \
    printf("CUDA error: %s at line %d in file %s\n", cudaGetErrorString(err), __LINE__, __FILE__); \
    exit(EXIT_FAILURE); \
  } \
}

__global__ void matrixMultKernel(float* A, float* B, float* C, int N) {
    int row = blockIdx.y * blockDim.y + threadIdx.y;
    int col = blockIdx.x * blockDim.x + threadIdx.x;

    if (row < N && col < N) {
        float value = 0.0f;
        for (int k = 0; k < N; ++k)
            value += A[row * N + k] * B[k * N + col];
        C[row * N + col] = value;
    }
}

void run_experiment(int matrix_size, int block_size) {
    size_t bytes = matrix_size * matrix_size * sizeof(float);    
    
    float *h_A, *h_B, *h_C;
    h_A = (float*)malloc(bytes);
    h_B = (float*)malloc(bytes);
    h_C = (float*)malloc(bytes);
    
    for (int i = 0; i < matrix_size * matrix_size; i++) {
        h_A[i] = rand() / (float)RAND_MAX;
        h_B[i] = rand() / (float)RAND_MAX;
    }
   
    float *d_A, *d_B, *d_C;
    cudaMalloc(&d_A, bytes);
    cudaMalloc(&d_B, bytes);
    cudaMalloc(&d_C, bytes);
    cudaCheckError();
    
    cudaMemcpy(d_A, h_A, bytes, cudaMemcpyHostToDevice);
    cudaMemcpy(d_B, h_B, bytes, cudaMemcpyHostToDevice);
    cudaCheckError();
    
    dim3 threadsPerBlock(block_size, block_size);
    dim3 blocksPerGrid((matrix_size + threadsPerBlock.x - 1) / threadsPerBlock.x,
                       (matrix_size + threadsPerBlock.y - 1) / threadsPerBlock.y);
    
    cudaEvent_t start, stop;
    cudaEventCreate(&start);
    cudaEventCreate(&stop);
    cudaEventRecord(start);
    
    matrixMultKernel<<<blocksPerGrid, threadsPerBlock>>>(d_A, d_B, d_C, matrix_size);
    cudaCheckError();
    
    cudaEventRecord(stop);
    cudaEventSynchronize(stop);    
    
    float milliseconds = 0;
    cudaEventElapsedTime(&milliseconds, start, stop);    
    
    cudaMemcpy(h_C, d_C, bytes, cudaMemcpyDeviceToHost);
    cudaCheckError();
    
    printf("Matrix size: %dx%d, Block Size: %dx%d, Time: %.6f ms\n",
           matrix_size, matrix_size, block_size, block_size, milliseconds);
    
    free(h_A);
    free(h_B);
    free(h_C);
    cudaFree(d_A);
    cudaFree(d_B);
    cudaFree(d_C);
    cudaEventDestroy(start);
    cudaEventDestroy(stop);
}

int main() {
    int matrix_sizes[] = {128, 256, 512, 1024, 2048};  
    int block_sizes[] = {8, 16, 32};             
    
    for (int i = 0; i < sizeof(matrix_sizes)/sizeof(matrix_sizes[0]); i++) {
        for (int j = 0; j < sizeof(block_sizes)/sizeof(block_sizes[0]); j++) {
            run_experiment(matrix_sizes[i], block_sizes[j]);
        }
    }
    
    return 0;
}