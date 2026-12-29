import matplotlib.pyplot as plt

sizes = [10, 100, 200, 500, 1000]
serial_times = [0.002, 1.473, 12.246, 192.945, 1566.52]
times_3 = [0.691, 1.07, 0.789, 1.199, 0.786]
times_6 = [45.741, 45.715, 58.831, 199.598, 1125.74]
times_9 = [187.725, 187.766, 167.649, 411.247, 1450.57]

speedup_3 = [serial / time for serial, time in zip(serial_times, times_3)]
speedup_6 = [serial / time for serial, time in zip(serial_times, times_6)]
speedup_9 = [serial / time for serial, time in zip(serial_times, times_9)]

efficiency_3 = [speed / 3 for speed in speedup_3]
efficiency_6 = [speed / 6 for speed in speedup_6]
efficiency_9 = [speed / 9 for speed in speedup_9]

fig, (ax1, ax2, ax3) = plt.subplots(3, 1, figsize=(10, 15))

ax1.plot(sizes, serial_times, marker='o', label='Serial')
ax1.plot(sizes, times_3, marker='x', label='MPI=3')
ax1.plot(sizes, times_6, marker='s', label='MPI=6')
ax1.plot(sizes, times_9, marker='^', label='MPI=9')
ax1.set_title('Execution Time')
ax1.set_xlabel('Matrix Size')
ax1.set_ylabel('Time (seconds)')
ax1.legend()
ax1.grid(True)

ax2.plot(sizes, [1]*len(sizes), linestyle='--', color='gray', label='Serial')
ax2.plot(sizes, speedup_3, marker='x', label='Speedup MPI=3')
ax2.plot(sizes, speedup_6, marker='s', label='Speedup MPI=6')
ax2.plot(sizes, speedup_9, marker='^', label='Speedup MPI=9')
ax2.set_title('Speedup')
ax2.set_xlabel('Matrix Size')
ax2.set_ylabel('Speedup Factor')
ax2.legend()
ax2.grid(True)

ax3.plot(sizes, [1]*len(sizes), linestyle='--', color='gray', label='Serial')
ax3.plot(sizes, efficiency_3, marker='x', label='Efficiency MPI=3')
ax3.plot(sizes, efficiency_6, marker='s', label='Efficiency MPI=6')
ax3.plot(sizes, efficiency_9, marker='^', label='Efficiency MPI=9')
ax3.set_title('Efficiency')
ax3.set_xlabel('Matrix Size')
ax3.set_ylabel('Efficiency')
ax3.legend()
ax3.grid(True)

plt.tight_layout()
plt.savefig("/home/lhl/4.2/picture")
plt.show()
