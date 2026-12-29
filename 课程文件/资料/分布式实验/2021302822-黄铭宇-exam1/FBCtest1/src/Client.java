import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * The Client class represents a simple HTTP client.
 *
 * Author: HuangMY
 */
public class Client {

    // Input reader from the keyboard
    static BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

    // Output writer to the screen (standard out)
    static PrintWriter screen = new PrintWriter(System.out, true);

    public static void main(String[] args) {
        try {
            // Create a new HttpClient object
            HttpClient myClient = new HttpClient();

            // Parse the input arguments
            if (args.length != 1) {
                System.err.println("Usage: Client <server>");
                System.exit(0);
            }

            // Connect to the input server
            myClient.connect(args[0]);

            // Read the GET request from the terminal
            screen.println(args[0] + " is listening to your request:");
            String request = keyboard.readLine();

            if (request.startsWith("GET")) {
                // Process the GET request
                myClient.processGetRequest(request, args[0]);
            } else if (request.startsWith("PUT")) {
                // Process the PUT request
                myClient.processPutRequest(request, args[0]);
            } else {
                // Do not process other requests
                screen.println("Bad request! \n");
                myClient.close();
                return;
            }

            // Get the headers and display them
            screen.println("Header: \n");
            screen.print(myClient.getHeader() + "\n");
            screen.flush();

            if (request.startsWith("GET")) {
                // Ask the user to input a name to save the GET resultant web page
                screen.println();
                screen.print("Enter the name of the file to save: ");
                screen.flush();
                String filename = keyboard.readLine();
                FileOutputStream outfile = new FileOutputStream(filename);

                // Save the response to the specified file
                String response = myClient.getResponse();
                outfile.write(response.getBytes("iso-8859-1"));
                outfile.flush();
                outfile.close();
            }

            // Close the client connection
            myClient.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
