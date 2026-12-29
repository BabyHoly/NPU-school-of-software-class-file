import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

import exceptions.InvalidUserException;
import exceptions.NoReceiverException;

/**
 * 实现了消息系统接口的类
 * @author ZSH
 */
public class MsgSys extends UnicastRemoteObject implements MsgSysInterface{

	private static final long serialVersionUID = 1L;
    
    private ArrayList<User> userList;

    /**
     * 构造函数
     * @throws RemoteException
     */
    protected MsgSys() throws RemoteException {
		super();
        userList = new ArrayList<User>();
	}

	@Override
	public boolean regist(String username, String password) throws RemoteException {
		for(User u:userList) {
			if(u.getUsername().equals(username)) return u.getPassword().equals(password);
		}
		userList.add(new User(username, password, new ArrayList<Message>()));
		return true;
	}

	@Override
	public ArrayList<User> showUsers() throws RemoteException {
		return userList;
	}

	@Override
	public ArrayList<Message> checkMessages(String username, String password) throws RemoteException, InvalidUserException {
		for(User u:userList) {
			if(u.getUsername().equals(username)) {
				if(u.getPassword().equals(password)) {
					return u.getMsgList();
				}else {
					throw new InvalidUserException();
				}
			}
		}
		throw new InvalidUserException();
	}

	@Override
	public boolean leaveMessage(String username, String password, String receiverName, String messageText) throws InvalidUserException, NoReceiverException {
		int i = 0;
		for(i = 0; i < userList.size(); i++){
			if(userList.get(i).getUsername().equals(username)) {
				if(userList.get(i).getPassword().equals(password)){
				    break;
				}else{
					throw new InvalidUserException();
				}
			}
		}
		if(i == userList.size()){
			throw new InvalidUserException();
		}
		int j = 0;
		for(j = 0; j < userList.size(); j++){
			if(userList.get(j).getUsername().equals(receiverName)){
				userList.get(j).addMsg(new Message(username, receiverName, messageText));
				break;
			}
		}
		if(j == userList.size()){
			throw new NoReceiverException();
		}
		return true;
	}
}
