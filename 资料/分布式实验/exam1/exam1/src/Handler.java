
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.URL;

/**
 * @author Xie implements {@link Runnable}
 */
public class Handler implements Runnable {// The thread responsible for communicating with a single clientã

	private Socket socket;
	private ProxyClient proxyClient;

	private byte[] buffer;
	private static int buffer_size = 8192;// The number of bytes of a file transferred at a time
	private static String CRLF = "\r\n";

	// Proxy server as the input and output stream of the serverÅ
	BufferedReader br = null;
	BufferedOutputStream ostream = null;

	/**
	 * Initialize the input and output stream object methodï
	 *
	 * @throws IOException
	 */
	public void initStream() throws IOException {
		br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		ostream = new BufferedOutputStream(socket.getOutputStream());
	}

	public Handler(Socket socket) {
		this.socket = socket;
		// Prevent the duplication every time you refresh the cache
		buffer = new byte[buffer_size];
		this.proxyClient = new ProxyClient();
	}

	@Override
	public void run() {// Execution content
		try {
			initStream();
			String info = null;

			URL url = null;

			// Get request information
			while ((info = br.readLine()) != null) {
				if (info.toLowerCase().startsWith("get")) {// Get a GET requestÇ
					doGet(info);
				} else if (info.toLowerCase().startsWith("from") || info.toLowerCase().startsWith("user-agent")) {
				} else {
					badRequest();
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				try {
					socket.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	/**
	 * Return Code 400 Bad Request
	 *
	 * @throws IOException
	 */
	private void badRequest() throws IOException {
		String response = "HTTP/1.0 400 Bad Request" + CRLF + CRLF;
		buffer = response.getBytes();
		ostream.write(buffer, 0, response.length());
		ostream.flush();
	}

	/**
	 * Implement the GET method based on the request informationï
	 *
	 * @param info Request information
	 * @return Is the GET method executed correctly?ï
	 * @throws Exception
	 */
	private boolean doGet(String info) throws Exception {
		URL url = null;

		String[] orders = info.split(" ");// Split requestÇ
		if (!(orders.length == 3)) {
			badRequest();
			return false;
		} else {
			url = new URL(orders[1]);
			requestGet(url);
			System.out.println("Get to " + url.getHost());
			responseGet();
		}
		return true;
	}

	/**
	 * Send a GET request based on the url Ç
	 *
	 * @param url url
	 * @throws Exception
	 */
	private void requestGet(URL url) throws Exception {
		// By default, connect to port 80.
		proxyClient.connect(url.getHost(), url.getPort() == -1 ? 80 : url.getPort());
		String request = "GET " + url.getFile() + " HTTP/1.1";
		proxyClient.processGetRequest(request, url.getHost());
	}

	/**
	 * Get a GET reply and return it to the proxy server client
	 *
	 * @throws IOException
	 */
	private void responseGet() throws IOException {
		String header = proxyClient.getHeader() + "\n";
		String body = proxyClient.getResponse();

		buffer = header.getBytes();
		ostream.write(buffer, 0, header.length());
		ostream.write(body.getBytes());

		ostream.flush();
	}

}
