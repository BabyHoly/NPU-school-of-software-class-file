import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.Socket;

/**
 * The HttpClient class represents a simple HTTP client.
 *
 * Author: HuangMY
 */

public class HttpClient {

    /**
     * Allow a maximum buffer size of 8192 bytes
     */
    private static int bs = 8192;

    /**
     * Response is stored in a byte array.
     */
    private byte[] buffer;

    /**
     * My socket to the world.
     */
    Socket socket = null;

    /**
     * Default port is 80.
     */
    private static final int PORT = 8000;

    /**
     * Output stream to the socket.
     */
    BufferedOutputStream os = null;

    /**
     * Input stream from the socket.
     */
    BufferedInputStream is = null;

    /**
     * StringBuffer storing the header
     */
    private StringBuffer header = null;

    /**
     * StringBuffer storing the response.
     */
    private StringBuffer response = null;

    /**
     * String to represent the Carriage Return and Line Feed character sequence.
     */
    static private String CRLF = "\r\n";
    static private String pathname = "E:\\FBCtest1in";

    /**
     * HttpClient constructor;
     */
    public HttpClient() {
        buffer = new byte[bs];
        header = new StringBuffer();
        response = new StringBuffer();
    }

    /**
     * <em>connect</em> connects to the input host on the default http port -- port
     * 80. This function opens the socket and creates the input and output streams
     * used for communication.
     */
    public void connect(String host) throws Exception {

        /**
         * Open my socket to the specified host at the default port.
         */
        socket = new Socket(host, PORT);

        /**
         * Create the output stream.
         */
        os = new BufferedOutputStream(socket.getOutputStream());

        /**
         * Create the input stream.
         */
        is = new BufferedInputStream(socket.getInputStream());
    }

    /**
     * <em>processGetRequest</em> process the input GET request.
     */
    public void processGetRequest(String request, String host) throws Exception {
        /**
         * Send the request to the server.
         */
        request += CRLF;
        request += "Host: " + host + CRLF;
        // Long connection blocking?		request += "Connection: Close" + CRLF + CRLF;
        buffer = request.getBytes();
        os.write(buffer, 0, request.length());
        os.flush();
        /**
         * waiting for the response.
         */
        processResponse();
    }

    /**
     * <em>processPutRequest</em> process the input PUT request.
     */
    public void processPutRequest(String request, String host) throws Exception {
        // =======start your job here============//
        String[] reqs = request.split(" ");
        File file = null;

        request += CRLF;
        request += "Host: " + host + CRLF;

        if (reqs.length == 3) {
            String fileDir = reqs[1];
            file = new File(pathname + fileDir);
            if (file.exists()) {
                request += "Content-length: " + file.length() + CRLF + CRLF;
            } else {
                request += "Content-length: 0" + CRLF + CRLF;
            }
        } else {
            request += "Content-length: 0" + CRLF + CRLF;
        }

        buffer = request.getBytes();
        os.write(buffer, 0, request.length());

        if (file != null && file.exists()) {
            getFileBody(file);
        }

        os.flush();
        processResponse();
        // =======end of your job============//
    }

    /**
     * Get the contents of the file
     *
     * @param saveFile Need to save the file from the server
     * @throws Exception
     */
    private void getFileBody(File saveFile) throws Exception {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(saveFile));
        while ((bufferedInputStream.read(buffer)) > 0) {
            os.write(buffer, 0, buffer.length);
            buffer = new byte[bs];
        }
        bufferedInputStream.close();
    }

    /**
     * <em>processResponse</em> process the server response.
     */
    public void processResponse() throws Exception {
        int last = 0, c = 0;
        /**
         * Process the header and add it to the header StringBuffer.
         */
        boolean inHeader = true; // loop control
        while (inHeader && ((c = is.read()) != -1)) {
            switch (c) {
                case '\r':
                    break;
                case '\n':
                    if (c == last) {
                        inHeader = false;
                        break;
                    }
                    last = c;
                    header.append("\n");
                    break;
                default:
                    last = c;
                    header.append((char) c);
            }
        }

        /**
         * Read the contents and add it to the response StringBuffer.
         */
        while (is.read(buffer) != -1) {
            response.append(new String(buffer, "iso-8859-1"));
        }
    }

    /**
     * Get the response header.
     */
    public String getHeader() {
        return header.toString();
    }

    /**
     * Get the server's response.
     */
    public String getResponse() {
        return response.toString();
    }

    /**
     * Close all open connections -- sockets and streams.
     */
    public void close() throws Exception {
        socket.close();
        is.close();
        os.close();
    }
}
