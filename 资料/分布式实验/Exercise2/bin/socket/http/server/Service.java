package http.server;


import java.io.*;
import java.net.Socket;
import java.util.StringTokenizer;

public class Service extends Thread {
    private Socket socket;
    private InputStream fileInputStream = null;
    private StringBuffer header = null;
    private BufferedOutputStream ostream = null;
    private BufferedInputStream istream = null;

    private static String CRLF = "\r\n";
    int len;
    String request;

    public Service(Socket socket) {
        this.socket = socket;
    }


    public void initStream() throws IOException { // 初始化输入输出流对象方法

        ostream = new BufferedOutputStream(socket.getOutputStream());
        istream = new BufferedInputStream(socket.getInputStream());
    }

    @Override
    public void run() {

        System.out.println("新连接，连接地址：" + socket.getInetAddress() + "：" + socket.getPort());
        try {
            this.initStream();
            while (true) {
                header = new StringBuffer();
                this.processHeader();

                if (!"".equals(request)) {
                    System.out.println("request:" + request);

                    StringTokenizer tokenizer = new StringTokenizer(request, " ");
                    String commmand = tokenizer.nextToken();
                    String status = null;
                    if ("get".equals(commmand)) {
                        String fileName = tokenizer.hasMoreTokens()?tokenizer.nextToken():"";
                        File file = new File("www/" + fileName);
                        //System.out.println(file.getCanonicalPath());


                        if (file.exists()&&file.isFile()) {
                            status = "HTTP/1.1 200 OK";
                            String header= null;
                            String fileContent = null;
                            if (request.contains(".jpg")) {
                                File htmlFile = new File("www/imgTemplate.html");
                                fileInputStream = new FileInputStream(htmlFile);
                                fileContent= new String(fileInputStream.readAllBytes(), "iso-8859-1");
                                System.out.println(file.getAbsolutePath());
                                int index = fileContent.indexOf("imgsource");
                                fileContent=fileContent.substring(0,index) + file.getAbsolutePath() +fileContent.substring(index+9);
                            } else {
                                fileInputStream = new FileInputStream(file);
                                fileContent = new String(fileInputStream.readAllBytes(), "iso-8859-1");
                            }
                            //System.out.println(fileContent);

                            header = status + CRLF + "Content-Length: " + fileContent.length() + CRLF + "Content-Type: text/html" + CRLF + CRLF;
                            ostream.write(header.getBytes());
                            ostream.write(fileContent.getBytes());
                            ostream.flush();
                            //System.out.println("...");
                        } else {
                            status = "HTTP/1.1 404 NOT FOUND";
                            String header = status + CRLF + "Content-Length: 0" + CRLF + "Content-Type: text/html" + CRLF + CRLF;
                            ostream.write(header.getBytes());
                            ostream.flush();
                        }


                    }
                    else if("put".equals(commmand)) {
                        String fileName = tokenizer.hasMoreTokens()?tokenizer.nextToken():"";
                        if("".equals(fileName) || len ==0 ){
                            status = "HTTP/1.1 400 BAD REQUEST";
                            String header = status + CRLF + "Content-Length: 0" + CRLF + "Content-Type: text/html" + CRLF + CRLF;
                            ostream.write(header.getBytes());
                            ostream.flush();
                        }else {

                            File file = new File("rec/" + fileName);
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            byte[] buffer = new byte[1024];
                            while(len>=1024){
                                istream.read(buffer,0,1024);
                                fileOutputStream.write(buffer,0,1024);
                                len-=1024;
                            }

                            istream.read(buffer,0,len);
                            fileOutputStream.write(buffer,0,len);
                            fileOutputStream.flush();

                            status = "HTTP/1.1 201 CREATED";
                            String header = status + CRLF + "Content-Length: 0" + CRLF + "Content-Type: text/html" + CRLF + CRLF;
                            ostream.write(header.getBytes());
                            ostream.flush();
                        }
                    }
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }




    public void processHeader() throws Exception {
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

        StringTokenizer tokenizer = new StringTokenizer(header.toString(), CRLF);
        request = tokenizer.nextToken();
        if (tokenizer.hasMoreTokens()) {
            String subStr = tokenizer.nextToken();
            len =  Integer.parseInt(subStr.substring("Content-Length: ".length()));

        }
    }

}
