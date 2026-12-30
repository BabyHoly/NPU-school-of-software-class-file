import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.*;
import javafx.stage.Stage;

 /** 
 * @ClassName ActivityApp
 * @author 吕昊临
 * @Description 主函数
 * @date 2023年11月15日
 * @version 1.0.0 
 */
public class ActivityApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(ActivityApp.class.getResource("lab5.fxml"));
        loader.setBuilderFactory(new JavaFXBuilderFactory());
        Parent root = loader.load();
        TeamController controller = loader.getController();
        controller.init();
        primaryStage.setTitle("Activity Management System");
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }


    public static void main(String[] args) {
        Application.launch(ActivityApp.class,args);
    }
}
