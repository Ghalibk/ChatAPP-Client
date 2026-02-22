package ma.aui.ghali;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    public static ConnectionInfo connectionInfo = null;
    public static ServerConnection serverConnection = null;

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    App.class.getResource("/ma/aui/ghali/MainView.fxml")
            );

            Scene scene = new Scene(loader.load(), 600, 400);
            stage.setTitle("ChatAPP");
            stage.setScene(scene);
            stage.show();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
