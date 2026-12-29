# 2.2 温度采集处理测试
    # coding:utf-8
    ############标准测试模板#######################
    ## Test:测试数据执行函数体，【测试数据】每一行数据调用一次Test
    ## arg:输入参数
    ## exp：预期输出
    import Manu 
    def Test(arg,exp):
        Protocol_温度传感器.温度值.Value=arg[1]
        bool=Protocol_温度传感器.Write()
        #API.Common.Timer.Normal.Sleep(1000)
      
        show=[]
        str0="序号："+str(arg[0])
        str1="设定温度："+str(arg[1])
        str2="预期温度："+str(exp[0])
        show.append(str0)
        show.append(str1)
        show.append(str2)
        #弹出对话框
        Manu.Check(show)


    ## Standard_Test:标准测试的方法入口，使用【测试数据】表循环调用Test方法
    Standard_Test(Test)


# 2.3 加热棒测试
    
    import math
    import Manu
    def VK(t, td, e1, e2):
        # t: 当前温度
        # td: 设定温度
        Dp = 0.05
        Di = 0.1
        Dd = 0.1
        e = td - t;
      
        result = Dp * ( e - e1 ) + Di * e + Dd * (e - 2*e1 + e2)
        return result
      
    def Test(arg,exp):
        global e1 # 上一次的温度， 设定温度-当前温度
        global e2 # 上上次的温度
        global V1 # 当前时刻的输出电压值
      
        # 通道清理
        seekresult = CH_232_加热棒.Clear()
        seekresult = CH_232_温度传感器.Clear()
      
        # 给温度采集器赋值， 当前温度
        Protocol_温度传感器.温度值.Value = arg[2]
        bool = Protocol_温度传感器.Write()
        API.Common.Timer.Normal.Sleep(1000)
      
        # arg[0]  序号
        # arg[1] 设定温度
        # arg[2] 当前温度
      
        #第一次
        if arg[0] == 1:
            e1 = arg[1] - arg[2]
        #第二次
        if arg[0] == 2:
            e2 = arg[1] - arg[2]
            Protocol_加热棒.BlockRead()
            V1 = Protocol_加热棒.加热棒输出电压.Value
        #三次以上
        if arg[0] > 2:
            V = VK(arg[2], arg[1], e1, e2) + V1
            print V1
            show = []
            str = "设定温度为：%d，室温为：%f" % (arg[1], arg[2])
            show.append(str)
            str = "预期电压为：%f" % (V)
            show.append(str)
            show.append("界面电压显示是否正确？")
            passed = Manu.Check(show)
            
            e2 = e1
            e1 = arg[1] - arg[2]
            Protocol_加热棒.BlockRead()
            V1 = Protocol_加热棒.加热棒输出电压.Value


    ## Standard_Test:标准测试的方法入口，使用【测试数据】表循环调用Test方法
    Standard_Test(Test)


# 2.4 散热风扇测试
    import Manu

    def Test(arg,exp):
        # 写入数据前，先清理通道
        seekresult = CH_232_温度传感器.Clear()
        seekresult = CH_232_散热风扇.Clear()
      
        # 写入第一次温度
        Protocol_温度传感器.温度值.Value = arg[1]
        bool = bool=Protocol_温度传感器.Write()
        API.Common.Timer.Normal.Sleep(500)
      
        #写入第二次温度
        Protocol_温度传感器.温度值.Value = arg[2]
        bool = Protocol_温度传感器.Write()
        API.Common.Timer.Normal.Sleep(500)
      
        CH_232_散热风扇.Clear()
      
        #写入第三次温度
        Protocol_温度传感器.温度值.Value = arg[3]
        bool = Protocol_温度传感器.Write()
        API.Common.Timer.Normal.Sleep(500)
      
        #确保控制散热风扇的指令能够正常发出去
        Protocol_散热风扇.BlockRead()
        show = []
        str = '第%d次期望散热风扇输出值：%s 实际输出值：%d' % (arg[0], exp[0], Protocol_散热风扇.操作指令.Value)
        show.append(str)
        Manu.Check(show)


        Standard_Test(Test)




# 3.1 温度传感器输入接口
    import Manu
    def Test(arg,exp):
        # 先清理温感通道
        seekresult = seekresult=CH_232_温度传感器.Clear()
        # 按空格分割字符串为列表
        str = arg[0].split(' ')
        data = []
        for i in str:
            # 将16进制整型的字符串转化为整形表示
            # 将16进制字符串转化为10进制整型表示
            data.append(int(i, 16))
        # 通道写入数据包
        bool = bool=CH_232_温度传感器.Write(data)
        show = []
        show.append(exp[0])
        Manu.Check(show)

    Standard_Test(Test)




# 3.2 控制加热棒输出接口测试
    #设定温度10℃
    def Main():
        print 'Hello world'
        seekresult=CH_232_加热棒.Clear()
        seekresult=CH_232_温度传感器.Clear()
        Protocol_温度传感器.温度值.Value = 20      #不加热
        bool=Protocol_温度传感器.Write()
        Protocol_加热棒.BlockRead()
        if Protocol_加热棒.包头.Value != 0xFFFA:
            print '包头错误，错误的包头为%x'%Protocol_加热棒.包头.Value
        if Protocol_加热棒.数据类型1.Value != 0x02:
            print '执行数据错误，错误的数据类型1为%d'%Protocol_加热棒.数据类型1.Value
        if Protocol_加热棒.数据类型2.Value != 0x11:
            print '工作电机组错误，错误的数据类型2数据为%x'%Protocol_加热棒.数据类型2.Value
        if Protocol_加热棒.数据长度.Value != 4:
            print '数据长度错误，错误的长度值为%d'%Protocol_加热棒.数据长度.Value
        if Protocol_加热棒.检验.Checked != True:
            print '检验值错误，错误的校验值为%x'%Protocol_加热棒.检验.Value
        if Protocol_加热棒.包尾.Value !=0x0F:
            print '包尾错误，错误的包尾为%x'%Protocol_加热棒.包尾.Value

        Protocol_温度传感器.温度值.Value = 5      #加热
        bool=Protocol_温度传感器.Write()
        Protocol_加热棒.BlockRead()
        if Protocol_加热棒.包头.Value != 0xFFFA:
            print '包头错误，错误的包头为%x'%Protocol_加热棒.包头.Value
        if Protocol_加热棒.数据类型1.Value != 0x02:
            print '执行数据错误，错误的数据类型1为%d'%Protocol_加热棒.数据类型1.Value
        if Protocol_加热棒.数据类型2.Value != 0x11:
            print '工作电机组错误，错误的数据类型2数据为%x'%Protocol_加热棒.数据类型2.Value
        if Protocol_加热棒.数据长度.Value != 4:
            print '数据长度错误，错误的长度值为%d'%Protocol_加热棒.数据长度.Value
        if Protocol_加热棒.检验.Checked != True:
            print '检验值错误，错误的校验值为%x'%Protocol_加热棒.检验.Value
        if Protocol_加热棒.包尾.Value !=0x0F:
            print '包尾错误，错误的包尾为%x'%Protocol_加热棒.包尾.Value
            
    Main()

    
# 3.3 控制散热风扇输出接口测试
    # 设定温度为10
    def Main():
        seekresult=CH_232_温度传感器.Clear()
        seekresult=CH_232_散热风扇.Clear()
        # 写入初始状态，保证风扇不转动
        for i in [8, 8, 8]:
            Protocol_温度传感器.温度值.Value = i
            bool=Protocol_温度传感器.Write()
            API.Common.Timer.Normal.Sleep(100)
        # 散热风扇阻塞获取数据包
        Protocol_散热风扇.BlockRead()
        if Protocol_散热风扇.包头.Value != 0xFFFA:
            print "包头错误，错误的包头为: %x" % Protocol_温度传感器.包头.Value
        if Protocol_散热风扇.数据类型1.Value != 0x02:
            print "数据类型1错误，错误的数据类型为: %x" % Protocol_散热风扇.数据类型1.Value
        if Protocol_散热风扇.数据类型2.Value != 0x22:
            print "数据类型2错误，错误的数据类型为: %x" % Protocol_散热风扇.数据类型2.Value
        if Protocol_散热风扇.数据长度.Value != 1:
            print "数据长度错误，错误的数据长度为: %d" % Protocol_散热风扇.数据长度.Value
        if Protocol_散热风扇.检验.Checked != True:
            print "检验和错误，错误的检验值为: %x" % Protocol_散热风扇.检验.Value
        if Protocol_温度传感器.包尾.Value != 0x0F:
             print "包尾错误，错误的包尾为: %x" % Protocol_散热风扇.包尾.Value
         
        print "---------------------------------------------------------------------------------"
        # 写入初始状态，保证散热风扇工作，来判断数据包是否正确
        seekresult=CH_232_散热风扇.Clear()
        for i in [15, 15, 15]:
           Protocol_温度传感器.温度值.Value = i
           bool=Protocol_温度传感器.Write()
           API.Common.Timer.Normal.Sleep(100)
        Protocol_散热风扇.BlockRead()
        if Protocol_散热风扇.包头.Value != 0xFFFA:
            print "包头错误，错误的包头为: %x" % Protocol_温度传感器.包头.Value
        if Protocol_散热风扇.数据类型1.Value != 0x02:
            print "数据类型1错误，错误的数据类型为: %x" % Protocol_散热风扇.数据类型1.Value
        if Protocol_散热风扇.数据类型2.Value != 0x22:
            print "数据类型2错误，错误的数据类型为: %x" % Protocol_散热风扇.数据类型2.Value
        if Protocol_散热风扇.数据长度.Value != 1:
            print "数据长度错误，错误的数据长度为: %d" % Protocol_散热风扇.数据长度.Value
        if Protocol_散热风扇.检验.Checked != True:
            print "检验和错误，错误的检验值为: %x" % Protocol_散热风扇.检验.Value
        if Protocol_温度传感器.包尾.Value != 0x0F:
             print "包尾错误，错误的包尾为: %x" % Protocol_散热风扇.包尾.Value
             
    Main()  

# 4.1 温控稳定时间性能需求测试
    # coding:utf-8
    #设定温度为10℃，初始恒温箱外部温度值为3℃
    def Main():
        # print 'Hello world'
        import time
        Tc = 10    #设定温度
        T0 = 0      #初始恒温箱外部温度值
      
        T = T0
        n = 0
        Fs = 0
        Va = 0   #上一次的输出电压
        time0 = time.time()
        while 1:
            seekresult=CH_232_温度传感器.Clear()
            seekresult=CH_232_加热棒.Clear()
            seekresult=CH_232_散热风扇.Clear()           
            Protocol_温度传感器.温度值.Value = T
            bool=Protocol_温度传感器.Write()
            Protocol_加热棒.BlockRead()
            Protocol_散热风扇.BlockRead()
            V = Protocol_加热棒.加热棒输出电压.Value
            if V<0:
                V=0
            # 计算加热棒的加热量
            Qi = V*V *0.2
            if Protocol_散热风扇.操作指令.Value == 1:       #风扇打开
                  Fs =2
            elif Protocol_散热风扇.操作指令.Value == 0:       #风扇关闭
                  Fs = 0
            # 计算散热风扇的散热量
            Qo = 0.1*(T - T0) + Fs
            #Qo = Fs
            # 温度的变化量
            T = T+(Qi-Qo)      #下次输出温度值
            if abs(T - Tc) < 0.5:
                  n=n+1
            else:
                 n=0
            # 当超过10次时
            if n >=10:
                  time1 = time.time()
                  print '稳定时间为%d'%(time1-time0)
                  if time1-time0 <=60:
                        print '温控稳定时间性能测试合格'
                  break
            # 当始终不能达到十次
            time2 = time.time()
            # 超时
            if time2-time0>60:
                  print '温控稳定时间性能测试不合格'
                  break
            API.Common.Timer.Normal.Sleep(1000)
      
    Main()
