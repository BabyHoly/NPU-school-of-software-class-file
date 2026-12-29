import java.io.IOException;

public class FileManageSystem {
    public static void main(String[] args) {
        Application app = new Application();
        try{
            app.run();
        }catch(IOException ioe){
            ioe.printStackTrace();
        }
    }
}
