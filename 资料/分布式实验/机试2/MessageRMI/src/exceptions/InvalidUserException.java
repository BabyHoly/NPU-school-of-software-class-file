package exceptions;

/**
 * 当用户信息有误（用户名不存在或密码错误）时抛出异常
 * @author ZSH
 */
public class InvalidUserException extends Exception{
	
	private static final long serialVersionUID = 1L;

	public InvalidUserException() {
        super("Invalid username or password!");
    }
}
