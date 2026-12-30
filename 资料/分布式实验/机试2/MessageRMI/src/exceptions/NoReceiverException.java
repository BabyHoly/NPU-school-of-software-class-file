package exceptions;

/**
 * 接收者不存在时，抛出此异常
 * @author ZSH
 */
public class NoReceiverException extends Exception {

	private static final long serialVersionUID = 1L;

	public NoReceiverException() {
        super("Receiver Not Found!");
    }
}

