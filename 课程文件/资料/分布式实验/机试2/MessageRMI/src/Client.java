import java.rmi.Naming;

/**
 * 客户端
 * @author  ZSH
 */
public class Client {
	
	/**
	 * @param args 启动参数
	 */
    public static void main(String[] args)
    {
    	if (args.length < 2){ //当输入参数小于2时，给出提示
    		System.out.println("Please input: java Client [username] [password]");
    	}
    	try{
        	MsgSysInterface msgSys = (MsgSysInterface) Naming.lookup("MsgSys"); //创建RMI远程调用对象
            new ClientHandler(msgSys).process(args);
    	}catch (Exception e){
    		System.out.println("Message System Client Exception: " + e);
    	}
    }
}