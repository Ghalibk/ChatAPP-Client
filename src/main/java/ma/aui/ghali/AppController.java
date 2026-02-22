package ma.aui.ghali;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class AppController {

    @FXML
    TextField usernameField;

    @FXML
    TextField serverAddressField;

    @FXML
    TextField serverPortField;

    @FXML
    Text errorText;

    @FXML
    private void onConnect() {
        try{
            String username = usernameField.getText();
            String serverAddress = serverAddressField.getText();
            String serverPort = serverPortField.getText();
            App.connectionInfo = new ConnectionInfo(serverAddress, Integer.parseInt(serverPort), username);
            App.serverConnection = new ServerConnection(App.connectionInfo);
            if(App.serverConnection.isConnected()){
                Parent chatRoot = FXMLLoader.load(
                        getClass().getResource("/ma/aui/ghali/ChatRoom.fxml")
                );
                usernameField.getScene().setRoot(chatRoot);
            }else {
                errorText.setText("Could not reach the server!");
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}
