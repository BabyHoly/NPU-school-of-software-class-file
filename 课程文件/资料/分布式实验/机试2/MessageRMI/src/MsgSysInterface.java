import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import exceptions.InvalidUserException;
import exceptions.NoReceiverException;

/**
 * 消息系统的接口
 * @authorZSH
 */
public interface MsgSysInterface extends Remote {
	
	/**
	 * 注册用户 
	 * @param username 用户名
	 * @param password 密码
	 * @return 是否注册成功
	 * @throws RemoteException
	 */
    public boolean regist(String username, String password) throws RemoteException;
    
    /**
     * 列出所有已注册用户
     * @return 
     * @throws RemoteException
     */
    public ArrayList<User> showUsers() throws RemoteException;
    
    /**
     * 显示用户收到的消息
     * @param username
     * @param password
     * @return
     * @throws RemoteException
     * @throws InvalidUserException 
     */
    public ArrayList<Message> checkMessages(String username, String password) throws RemoteException, InvalidUserException;
    
    /**
     * 向其他用户留言
     * @param username
     * @param password
     * @param receiver
     * @param message
     * @return 留言是否成功
     * @throws RemoteException
     * @throws InvalidUserException 
     * @throws NoReceiverException 
     */
    public boolean leaveMessage(String username, String password, String receiver, String message) throws RemoteException, InvalidUserException, NoReceiverException;
}
