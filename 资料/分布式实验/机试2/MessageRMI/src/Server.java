import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

/**
 * 消息服务器
 * @author ZSH
 */
public class Server {
	
	/**
	 * 启动
	 * @param args
	 */
    public static void main(String[] args) {
    	try{
    		//端口 1099
    		LocateRegistry.createRegistry(1099);
    		
    		//创建实例
    		MsgSysInterface msgSys = new MsgSys();
    		
    		//服务名称为MsgSys
    		Naming.rebind("MsgSys", msgSys);
    		
    		System.out.println("Message System Server is Ready.");
    	}catch (Exception e){
    		System.out.println("Message System Server failed: " + e);
    	}
    }
}