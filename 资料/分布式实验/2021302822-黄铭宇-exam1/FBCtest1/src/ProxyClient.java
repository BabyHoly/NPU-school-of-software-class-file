import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.net.Socket;

/**
 * The ProxyClient class represents a simple HTTP proxy client.
 *
 * Author: HuangMY
 */
public class ProxyClient {

    /**
     * Allow a maximum buffer size of 8192 bytes
     */
    private static int bs = 8192;

    /**
     * String to represent the Carriage Return and Line Feed character sequence.
     */
    private static String CRLF = "\r\n";

    /**
     * Response is stored in a byte array.
     */
    private byte[] buffer;
    private StringBuffer header = null;
    private StringBuffer response = null;

    /**
     * My socket to the world.
     */
    private Socket proxySocket = null;

    // Proxy server as the input and output stream of the client?
    BufferedOutputStream os = null;
    BufferedInputStream is = null;

    /**
     * ProxyClient constructor;
     */
    public ProxyClient() {
        buffer = new byte[bs];
        header = new StringBuffer();
        response = new StringBuffer();
    }

    /**
     * <em>connect</em> connects to the input host on the port This function opens
     * the socket and creates the input and output streams used for communication.
     *
     * @param host Connecting host
     * @param port Connection port
     */
    public void connect(String host, int port) throws Exception {

        /**
         * Open my socket to the specified host at the default port.
         */
        proxySocket = new Socket(host, port);

        /**
         * Create the output stream.
         */
        os = new BufferedOutputStream(proxySocket.getOutputStream());

        /**
         * Create the input stream.
         */
        is = new BufferedInputStream(proxySocket.getInputStream());
    }

    /**
     *
     * <em>processGetRequest</em> process the input GET request.
     *
     * @param request Request
     * @param host    Host
     * @throws Exception
     */
    public void processGetRequest(String request, String host) throws Exception {
        /**
         * Send the request to the server.
         */
        request += CRLF;
        request += "Host: " + host + CRLF;
        // Long connection blocking?
        request += "Connection: Close" + CRLF + CRLF;
        buffer = request.getBytes();
        os.write(buffer, 0, request.length());
        os.flush();
        /**
         * waiting for the response.
         */
        processResponse();
    }

    /**
     * <em>processResponse</em> process the server response.
     *
     * @throws Exception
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
        proxySocket.close();
        is.close();
        os.close();
    }
}
