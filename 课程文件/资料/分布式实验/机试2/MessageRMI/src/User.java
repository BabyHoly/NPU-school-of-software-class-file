import java.io.Serializable;
import java.util.ArrayList;

/**
 * 用户类
 * @author ZSH
 */
public class User implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String username;
    private String password;
    ArrayList<Message> msgList;
    
    /**
     * 构造函数
     * @param username   用户名
     * @param password   密码
     * @param msgList    用户消息列表
     */
    public User(String username, String password, ArrayList<Message> msgList)
    {
    	super();
    	this.username = username;
    	this.password = password;
    	this.msgList = msgList;
    }
    
    /**
     * 取得用户名
     * @return 
     */
    public String getUsername()
    {
    	return username;
    }
    
    /**
     * 取得密码
     * @return
     */
    public String getPassword()
    {
    	return password;
    }
    
    /**
     * 设置密码
     * @param password
     */
    public void setPassword(String password)
    {
    	this.password = password;
    }
    
    /**
     * 取得当前用户消息列表
     * @return 
     */
    public ArrayList<Message> getMsgList()
    {
    	return msgList;
    }
   
    
    /**
     * 在当前用户的列表添加消息
     * @param msg
     */
    public void addMsg(Message msg)
    {
    	this.msgList.add(msg);
    }
    
    /**
     * 将用户类转为字符串输出
     */
    public String toString()
    {
    	return "[username: " + username 
    			+ ",message received: " + msgList.size() + "]";
    }
}