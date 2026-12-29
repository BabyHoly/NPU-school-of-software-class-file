package http.client;

import java.awt.image.CropImageFilter;
import java.io.*;
import java.net.Socket;
import java.util.StringTokenizer;

/**
 * Class <em>HttpClient</em> is a class representing a simple HTTP http.client.
 *
 * @author wben
 */

public class Session {

    private static int port = 80;
    private static int buffer_size = 8196;
    private byte[] buffer;
    Socket socket = null;
    private static final int PORT = 80;
    BufferedOutputStream ostream = null;
    BufferedInputStream istream = null;
    FileInputStream fileInputStream = null;
    private StringBuffer header = null;
    private StringBuffer response = null;
    static private String CRLF = "\r\n";

    public void connect(String host) throws Exception {
        socket = new Socket(host, PORT);
        ostream = new BufferedOutputStream(socket.getOutputStream());
        istream = new BufferedInputStream(socket.getInputStream());

    }

    public void init() {
        buffer = new byte[buffer_size];
        header = new StringBuffer();
        response = new StringBuffer();
    }

    public void processGetRequest(String request) throws Exception {
        this.init();
        request += CRLF + CRLF;
        buffer = request.getBytes();
        ostream.write(buffer, 0, request.length());
        ostream.flush();
        processResponse();
    }


    public void processPutRequest(String request) throws Exception {
        //=======start your job here============//
        this.init();
        StringTokenizer tokenizer = new StringTokenizer(request, " ");
        tokenizer.nextToken();
        String fileName = tokenizer.hasMoreTokens() ? tokenizer.nextToken() : "";
        File file = new File(fileName);
        //System.out.println(file.getCanonicalPath());

        if (file.exists() && file.isFile()) {
            fileInputStream = new FileInputStream(file);
            buffer = fileInputStream.readAllBytes();
            request += CRLF+"Content-Length: " + buffer.length +CRLF+CRLF;
            ostream.write(request.getBytes());
            ostream.write(buffer);
            ostream.flush();
            //System.out.println("---");
        } else {
            request += CRLF+"Content-Length: 0" +CRLF+CRLF;
            ostream.write(request.getBytes());
            ostream.flush();
        }

        processResponse();

        //=======end of your job============//
    }

    public void processResponse() throws Exception {
        int last = 0, c = 0;
        boolean inHeader = true; // loop control
        while (inHeader && ((c = istream.read()) != -1)) {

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
        //System.out.println(buffer.length);
        //System.out.println(getLength());

        int length = getLength();
        while (length >= buffer.length) {
            istream.read(buffer);
            response.append(new String(buffer, "iso-8859-1"));

            length -= buffer.length;
        }
        istream.read(buffer, 0, length);
        response.append(new String(buffer, 0, length, "iso-8859-1"));
        //System.out.println(response);
        //System.out.println("=====================");

    }

    public int getLength() {
        StringTokenizer tokenizer = new StringTokenizer(header.toString(), CRLF);
        while (tokenizer.hasMoreTokens()) {
            String subStr = tokenizer.nextToken();
            if (subStr.startsWith("Content-Length: ")) {
                return Integer.parseInt(subStr.substring(16));
            }
        }
        return 0;
    }



    public String getHeader() {
        return header.toString();
    }

    public String getResponse() {
        return response.toString();
    }

    public void close() throws Exception {
        socket.close();
        istream.close();
        ostream.close();
    }
}
