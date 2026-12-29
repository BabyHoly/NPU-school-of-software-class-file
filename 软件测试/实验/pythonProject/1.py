import numpy as np
import matplotlib.pyplot as plt

# 读取txt文件
#data = np.loadtxt('Test.txt')

# 提取时间和电压数据
time = [1,2,3]
voltage = [1,2,3]

# 绘制时域图像


plt.xlabel('Time (s)')
plt.ylabel('Voltage (V)')
plt.title('Time Domain Signal')
plt.grid(True)
plt.plot(time, voltage)

'''
# 进行傅里叶变换
N = len(voltage)
T = time[1] - time[0]  # 采样间隔
yf = np.fft.fft(voltage)
xf = np.fft.fftfreq(N, T)

# 只取前半部分频率
xf = xf[:N//2]
yf = yf[:N//2]

# 绘制频域图像
plt.subplot(2, 1, 2)
plt.plot(xf, 2.0/N * np.abs(yf), label='Magnitude Spectrum')
plt.xlabel('Frequency (Hz)')
plt.ylabel('Magnitude')
plt.title('Frequency Domain Signal')
plt.grid(True)
plt.legend()
'''
# 显示图像

plt.show()

