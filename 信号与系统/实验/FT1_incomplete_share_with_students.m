% 单边指数信号的频谱数值求解实现代码
clear all
close all
syms t w;%定义变量
dt=0.01%步长为10/1000=0.01
j=sqrt(-1);%定义虚数
Tmax= 50; %时间长度
t=0.01:dt:Tmax%从-5到5截取了1000个点，此时dt=（5+5）/1000=0.01；注意时间起点从0开始，因为是因果信号
N = length(t);
w=[-15:1/Tmax:15]';
Fw=zeros(length(w),1); % 需要定义Fw为一个向量，向量维度需要与自变量w的维度相同
for m = 1:length(w) % 对于每一个w，利用离散求和可以计算获得一个Fw
    w1 = w(m);
    %%-------------------------------------------------------------------------------------
     % 编写程序。对于每一个给定的角频率w，计算积分，也就是对所有的时间对应的量进行离散求和

     %%-----------------------------------------------------------------------------------
end
amplitude=abs(Fw);%求幅度谱
subplot(2,1,1);
plot(w,amplitude)%展示幅度谱
xlabel('角频率/弧度'); ylabel('幅度谱')
grid on
title('Amplitude Spectrum')

phase=angle(Fw);%求相位谱
subplot(2,1,2);
plot(w,phase);%展示相位谱
xlabel('角频率/弧度'); ylabel('相位谱/弧度')
grid on
title('Phase Spectrum')