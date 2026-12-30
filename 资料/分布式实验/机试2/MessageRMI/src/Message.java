import java.io.Serializable;
import java.util.Date;

/**
 * 消息类
 * @author ZSH
 * 
 */
public class Message implements Serializable {
	

	private static final long serialVersionUID = 1L;
	private String creator; //创建（发送）者
    private String receiver; //接收者
    private Date createTime; //留言时间
    private String text; //留言内容
    
    /**
     	* 构造函数
     * @param creator    创建（发送）者
     * @param receiver   接收者
     * @param text       留言内容
     */
    public Message(String creator, String receiver, String text) {
        this.creator = creator;
        this.receiver = receiver;
        this.text = text;
        this.createTime = new Date();
    }
    
    /**
     	* 找出消息的创建者
     * @return 
     */
    public String getCreator() {
        return creator;
    }
    
    
    /**
     * 取得消息接收者
     * @return 
     */
    public String getReceiver() {
        return receiver;
    }
    
    /**
     * 取得消息创建时间
     * @return 
     */
    public Date getCreateTime() {
        return createTime;
    }
    
    /**
     * 取得消息内容
     * @return 
     */
    public String getText() {
        return text;
    }
    
    /**
     * 将消息内容转为字符串输出
     */
    public String toString()
    {
    	return "[Creator: " + creator + "]\n" +
                "[Receiver: " + receiver + "]\n" +
    		   "[Create Time: " + createTime + "]\n" +
    		   "[Content: " + text + "]";
    }
}
