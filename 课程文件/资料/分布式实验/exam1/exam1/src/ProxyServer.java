
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author Xie
 */
public class ProxyServer {
    ServerSocket serverSocket;

    private final int PORT = 8000;//TCP port
    private final int POOLSIZE = 4;// The number of simultaneous worker threads in a single processor thread pool
    ExecutorService executorService;// Thread Pool

    public ProxyServer() throws IOException {
        serverSocket = new ServerSocket(PORT);//Create a server-side socketó
        //Create a thread pool
        // Runtime's availableProcessors() method returns the number of processors available in the current system.
        // The number of threads is determined by the JVM based on the system.áè
        executorService = Executors.newFixedThreadPool(Runtime.getRuntime().
                availableProcessors() * POOLSIZE);
        System.out.println("Server startup, port number 8000");
    }

    /**
     * implement service
     */
    public void service(){
        Socket socket = null;
        while (true) {
            try {
                socket = serverSocket.accept();//Waiting for user connection
                executorService.execute(new Handler(socket));// Give execution to the thread pool to maintain	
            } catch (IOException e) {
    e.printStackTrace();
            }
        }
    }

    public static void main(String args[]) throws IOException{
        new ProxyServer().service();// Start service
    }
}
