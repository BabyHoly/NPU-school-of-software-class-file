#include <cuda_runtime.h>
#include <stdio.h>
#include <stdlib.h>

__global__ void add(const int *dev_a, const int *dev_b, int *dev_c, int n) {
    int i = threadIdx.x + blockIdx.x * blockDim.x;
    if (i < n) { 
        dev_c[i] = dev_a[i] + dev_b[i];
    }
}

int main(int argc, char **argv) {
    int n = atoi(argv[1]);

    size_t bytes = n * sizeof(int);

    int *host_a = (int *)malloc(bytes);
    int *host_b = (int *)malloc(bytes);
    int *host_c = (int *)malloc(bytes);

    for (int i = 0; i < n; ++i) {
        host_a[i] = i;
        host_b[i] = i << 1;
    }

    int *dev_a, *dev_b, *dev_c;

    cudaError_t err = cudaMalloc((void **)&dev_a, bytes);
    cudaMalloc((void **)&dev_b, bytes);
    cudaMalloc((void **)&dev_c, bytes);

    cudaEvent_t start, stop;
    cudaEventCreate(&start);
    cudaEventCreate(&stop);
    cudaEventRecord(start);

    err = cudaMemcpy(dev_a, host_a, bytes, cudaMemcpyHostToDevice);
    err = cudaMemcpy(dev_b, host_b, bytes, cudaMemcpyHostToDevice);

    int threadsPerBlock = 256;
    int blocksPerGrid = (n + threadsPerBlock - 1) / threadsPerBlock;
    add<<<blocksPerGrid, threadsPerBlock>>>(dev_a, dev_b, dev_c, n);

    cudaDeviceSynchronize();

    err = cudaMemcpy(host_c, dev_c, bytes, cudaMemcpyDeviceToHost);

    cudaEventRecord(stop);
    cudaEventSynchronize(stop);
    float milliseconds = 0;
    cudaEventElapsedTime(&milliseconds, start, stop);

    printf("size %d\n", n);
    printf("Execution time: %.3f ms\n", milliseconds);

    free(host_a);
    free(host_b);
    free(host_c);
    cudaFree(dev_a);
    cudaFree(dev_b);
    cudaFree(dev_c);
    cudaEventDestroy(start);
    cudaEventDestroy(stop);

    return 0;
}