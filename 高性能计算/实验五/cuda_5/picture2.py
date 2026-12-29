import matplotlib.pyplot as plt
import numpy as np

# 数据
matrix_sizes = [128, 256, 512, 1024, 2048]
block_8_time = [0.022464, 0.068672, 0.441568, 3.452256, 28.888704]
block_16_time = [0.016384, 0.056480, 0.356960, 2.787328, 21.976929]
block_32_time = [0.019456, 0.063136, 0.383104, 3.105696, 24.439520]


def calculate_flops(size, time):
    
    flops = (size*size) / (time*1e3)
    return flops

flops_block_8 = [calculate_flops(size, time) for size, time in zip(matrix_sizes, block_8_time)]
flops_block_16 = [calculate_flops(size, time) for size, time in zip(matrix_sizes, block_16_time)]
flops_block_32 = [calculate_flops(size, time) for size, time in zip(matrix_sizes, block_32_time)]

plt.figure(figsize=(12, 6))

plt.plot(matrix_sizes, flops_block_8, marker='o', label='BLOCK_SIZE 8x8')
plt.plot(matrix_sizes, flops_block_16, marker='s', label='BLOCK_SIZE 16x16')
plt.plot(matrix_sizes, flops_block_32, marker='^', label='BLOCK_SIZE 32x32')

plt.title('FLOPS Comparison of Different BLOCK_SIZE on CUDA Matrix Multiplication')
plt.xlabel('Matrix Size')
plt.ylabel('FLOPS')
plt.xscale('log')  
plt.yscale('log')  
plt.grid(True, which="both", ls="--")

plt.legend()

plt.tight_layout()
plt.show()

plt.savefig("/home/lhl/cuda_5/picture2")