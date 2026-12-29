package http.client;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Class <em>Client</em> is a class representing a simple HTTP http.client.
 *
 * @author wben
 */

public class Client {

    /**
     * default HTTP port is port 80
     */
    private static int port = 80;

    /**
     * Allow a maximum buffer size of 8192 bytes
     */
    private static int buffer_size = 8192;

    /**
     * The end of line character sequence.
     */
    private static String CRLF = "\r\n";

    /**
     * Input is taken from the keyboard
     */
    static BufferedReader keyboard = new BufferedReader(new InputStreamReader(
            System.in));

    /**
     * Output is written to the screen (standard out)
     */
    static PrintWriter screen = new PrintWriter(System.out, true);

    public static void main(String[] args) throws Exception {
        Session session = new Session();
        try {
            if (args.length != 1) {
                System.err.println("Usage: Client <server>");
                System.exit(0);
            }
            session.connect(args[0]);

            screen.println(args[0] + " is listening to your request: (put face.jpg)");
            while (true) {
                System.out.println("请输入命令:");
                String request = keyboard.readLine();

                if (request.startsWith("get ")) {
                    session.processGetRequest(request);
                    screen.println("Header: \n");
                    screen.print(session.getHeader() + "\n");
                    screen.flush();
                } else if (request.startsWith("put ")) {
                    session.processPutRequest(request);
                    screen.println("Header: \n");
                    screen.print(session.getHeader() + "\n");
                    screen.flush();
                } else {
                    screen.println("无效命令 \n");
                }


                if (request.startsWith("get") ) {

                    screen.println();
                    screen.print("Enter the name of the file to save: ");
                    screen.flush();
                    String filename = keyboard.readLine();
                    FileOutputStream outfile = new FileOutputStream(filename);
                    String response = session.getResponse();
                    outfile.write(response.getBytes("iso-8859-1"));
                    outfile.flush();
                    outfile.close();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            session.close();
        }

    }
}
