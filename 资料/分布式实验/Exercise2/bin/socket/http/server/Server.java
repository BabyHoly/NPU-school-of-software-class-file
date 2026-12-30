

import http.server.Service;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
        public static void main(String[] args) throws IOException {
            ServerSocket serverSocket = new ServerSocket(80,3);
            System.out.println("服务器已经启动");
            Socket socket = null;
            ExecutorService executorService = Executors.newFixedThreadPool(6);//线程池
            while (true) {
                socket = serverSocket.accept();
                executorService.execute(new Service(socket));//分配线程
                //System.out.println(socket.getInetAddress().toString()+""+socket.getPort());
            }
        }


    }

