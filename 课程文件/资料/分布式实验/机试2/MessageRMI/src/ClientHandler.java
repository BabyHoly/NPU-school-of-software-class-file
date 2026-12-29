import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.rmi.RemoteException;
import java.util.ArrayList;

import exceptions.InvalidUserException;
import exceptions.NoReceiverException;

/**
 * 客户端消息处理类
 * @author ZSH
 *
 */
public class ClientHandler {
	
    private MsgSysInterface msgSys;
    private String username;
    private String password;
    
    /**
     * 构造函数
     * @param msgSys
     */
    public ClientHandler(MsgSysInterface msgSys)
    {
    	this.msgSys = msgSys;
    }
    
    /**
     * 处理启动参数，注册用户
     * @param startArgs
     * @throws IOException 
     * @throws InvalidUserException 
     * @throws NoReceiverException 
     */
    public void process(String[] startArgs) throws IOException, InvalidUserException, NoReceiverException
    {
    	username = startArgs[0];
    	password = startArgs[1];
    	if(!handleRegist()){
    		System.exit(1);
    	}else{
    		if(startArgs.length > 2){
    			switch (startArgs[2]){
                case "showusers":
                    showUsrHandler();
                    break;
                case "checkmessages":
                    checkMsgsHandler();
                    break;
                case "leavemessage":
                	try{
                		leaveMsgHandler(startArgs[3], startArgs[4]);
                	}catch (ArrayIndexOutOfBoundsException e){
                		System.out.println("please input the receiver and message text!");
                	}
                    break;
                default:
                    System.out.println("Invalid command!");
    			}
    		}    		
    		
    		System.out.println("Welcome!\n"
    				+ "showusers(s)                          show all the users in this system, you can input 's' for short\n"
    				+ "checkmessages(c)                      show your messages\n"
    				+ "leavemessage(l) [receiver] [content]  send message to other users\n"
					+ "help                                  help menu\n"
    				+ "quit                                  quit the system");
           	BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            String line = "";
            while (!line.toUpperCase().equals("QUIT")) {
                System.out.print(">> ");
                line = in.readLine();
                String[] split = line.split(" "); //利用空格划分
                switch (split[0]) {
                	case "s":
                	case "showusers":
                        showUsrHandler();
                        break;
                	case "c":
                    case "checkmessages":
                        checkMsgsHandler();
                        break;
					case "help":
						System.out.println(
								  "showusers(s)                          show all the users in this system, you can input 's' for short\n"
								+ "checkmessages(c)                      show your messages\n"
								+ "leavemessage(l) [receiver] [content]  send message to other users\n"
								+ "help                                  help menu\n"
								+ "quit                                  quit the system");
						break;
                    case "l":
                    case "leavemessage":
                    	try{
                    		if(split.length>3){ //输入的字符串数量大于3
								System.out.println("please input the receiver and message text(l zsh 666)!");
							}
                    		else{
                    			leaveMsgHandler(split[1], split[2]);
                    		}
                    	}catch (ArrayIndexOutOfBoundsException e){
                    		System.out.println("please input the receiver and message text(l zsh 666)!");
                    	}
                    	break;
                    case "quit":
                        break;
                    default:
                        System.out.println("Invalid command!");
                }
            } ;
    	}
    }
    
    /**
     * 注册用户
     * @return 	是否注册成功
     * @throws RemoteException
     */
    private boolean handleRegist() throws RemoteException 
    {
    	boolean success = msgSys.regist(username, password);
    	if(success){
    		System.out.println("Login(Regist) success!");
    	}else{
    		System.err.println("Login failed! Username already exists! Please check your username/password!");
    	}
    	return success;
    }
    
    /**
     * 显示所有已注册用户
     * @throws RemoteException
     */
    private void showUsrHandler() throws RemoteException
    {
    	for(User u:msgSys.showUsers()) {
    		System.out.println(u);
    	}
    }
    
    /**
     * 显示当前用户收到的消息
     * @return 有无消息
     * @throws RemoteException
     * @throws InvalidUserException 
     */
    private void checkMsgsHandler() throws RemoteException, InvalidUserException
    {
    	try{
        	ArrayList<Message> msgList = msgSys.checkMessages(username, password);
        	int i=0;
        	for(Message m : msgList){
        		System.out.println("------------------------------------------");
        		System.out.println("Message" + (++i) + ": \n" + m);
        		System.out.println("------------------------------------------");
        	}
        	if(msgList.size() == 0){
        		System.out.println("There is no message.");
        	}
    	}catch(Exception e){
    		System.out.println(e);
    	}
    }
    /**
     * 向其他用户留言
     * @param receiver 接收方
     * @param text 消息内容
     * @return 是否发送成功
     * @throws RemoteException
     * @throws NoReceiverException 
     * @throws InvalidUserException 
     */
    private boolean leaveMsgHandler(String receiver, String text) throws RemoteException, InvalidUserException, NoReceiverException
    {
    	try{
    		if(username.equals(receiver)){
				System.out.println("You cannot leave messages for yourself!"); //用户不能给自己留言
				return false;
			}else{
        		boolean success = msgSys.leaveMessage(username, password, receiver, text);
				System.out.println("Message successfully!");
            	return success;
    		}
    	}catch (Exception e){
    		System.out.println(e);
    		return false;
    	}
    }
}
