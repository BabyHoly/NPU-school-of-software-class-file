import matplotlib.pyplot as plt
import numpy as np

# 数据
matrix_sizes = [10, 100, 200, 500, 1000]

cpu1_thread_times = [0.006, 2.881, 23.349, 422.211, 3415.137]
cpu3_thread_times = [0.006, 2.972, 23.102, 425.431, 3420.157]
cpu5_thread_times = [0.005, 3.011, 23.186, 431.028, 3447.471]
cuda_kernel1_times = [0.031, 0.029, 0.042, 0.335, 2.969]
cuda_kernel2_times = [0.020, 0.029, 0.050, 0.438, 3.407]

# 计算加速比
speedup_cpu1 = [1] * len(matrix_sizes)
speedup_cpu3 = [cpu1_thread_times[i] / cpu3_thread_times[i] for i in range(len(matrix_sizes))]
speedup_cpu5 = [cpu1_thread_times[i] / cpu5_thread_times[i] for i in range(len(matrix_sizes))]
speedup_cuda_kernel1 = [cpu1_thread_times[i] / cuda_kernel1_times[i] for i in range(len(matrix_sizes))]
speedup_cuda_kernel2 = [cpu1_thread_times[i] / cuda_kernel2_times[i] for i in range(len(matrix_sizes))]

# 计算FLOPS 
def calculate_flops(size, time):
    return size**3 / (time * 1e3)

flops_cpu = [calculate_flops(size, time) for size, time in zip(matrix_sizes, cpu1_thread_times)]
flops_cuda_kernel1 = [calculate_flops(size, time) for size, time in zip(matrix_sizes, cuda_kernel1_times)]
flops_cuda_kernel2 = [calculate_flops(size, time) for size, time in zip(matrix_sizes, cuda_kernel2_times)]

# 创建图表
plt.figure(figsize=(18, 6))

# 加速比图表
plt.subplot(1, 3, 1)
plt.plot(matrix_sizes, speedup_cpu1, marker='o', label='CPU 1 Thread')
plt.plot(matrix_sizes, speedup_cpu3, marker='o', label='CPU 3 Threads')
plt.plot(matrix_sizes, speedup_cpu5, marker='o', label='CPU 5 Threads')
plt.plot(matrix_sizes, speedup_cuda_kernel1, marker='o', label='CUDA Kernel 1')
plt.plot(matrix_sizes, speedup_cuda_kernel2, marker='o', label='CUDA Kernel 2')
plt.title('Speedup Comparison')
plt.xlabel('Matrix Size')
plt.ylabel('Speedup')
plt.xscale('log')
plt.yscale('log')
plt.legend()
plt.grid(True, which="both", ls="--")

# FLOPS图表
plt.subplot(1, 3, 2)
plt.plot(matrix_sizes, flops_cpu, marker='o', label='CPU 1 Thread')
plt.plot(matrix_sizes, flops_cuda_kernel1, marker='o', label='CUDA Kernel 1')
plt.plot(matrix_sizes, flops_cuda_kernel2, marker='o', label='CUDA Kernel 2')
plt.title('GFLOPS Comparison')
plt.xlabel('Matrix Size')
plt.ylabel('GFLOPS')
plt.xscale('log')
plt.yscale('log')
plt.legend()
plt.grid(True, which="both", ls="--")

# 初始运行时间与其他线程/内核运行时间图表
plt.subplot(1, 3, 3)
plt.plot(matrix_sizes, cpu1_thread_times, marker='o', label='Initial (CPU 1 Thread)')
plt.plot(matrix_sizes, cpu3_thread_times, marker='o', label='CPU 3 Threads')
plt.plot(matrix_sizes, cpu5_thread_times, marker='o', label='CPU 5 Threads')
plt.plot(matrix_sizes, cuda_kernel1_times, marker='o', label='CUDA Kernel 1')
plt.plot(matrix_sizes, cuda_kernel2_times, marker='o', label='CUDA Kernel 2')
plt.title('Runtime Comparison')
plt.xlabel('Matrix Size')
plt.ylabel('Time (seconds)')
plt.xscale('log')
plt.yscale('log')
plt.legend()
plt.grid(True, which="both", ls="--")

plt.tight_layout()
plt.show()
plt.savefig("/home/lhl/cuda_5/picture")