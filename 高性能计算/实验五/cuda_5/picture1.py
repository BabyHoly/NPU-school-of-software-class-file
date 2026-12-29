import matplotlib.pyplot as plt
import numpy as np

matrix_sizes = [128, 256, 512, 1024, 2048]
block_8_time = [0.022464, 0.068672, 0.441568, 3.452256, 28.888704]
block_16_time = [0.016384, 0.056480, 0.356960, 2.787328, 21.976929]
block_32_time = [0.019456, 0.063136, 0.383104, 3.105696, 24.439520]

plt.figure(figsize=(12, 6))

plt.plot(matrix_sizes, block_8_time, marker='o', label='BLOCK_SIZE 8x8')
plt.plot(matrix_sizes, block_16_time, marker='s', label='BLOCK_SIZE 16x16')
plt.plot(matrix_sizes, block_32_time, marker='^', label='BLOCK_SIZE 32x32')

plt.title('Impact of BLOCK_SIZE on CUDA Matrix Multiplication Performance')
plt.xlabel('Matrix Size')
plt.ylabel('Runtime (seconds)')
plt.xscale('log')  
plt.yscale('log')  
plt.grid(True, which="both", ls="--")

plt.legend()

plt.tight_layout()
plt.show()

plt.savefig("/home/lhl/cuda_5/picture1")