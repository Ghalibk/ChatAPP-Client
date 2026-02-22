package ma.aui.ghali;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import javafx.util.Duration;


public class ChatRoomController {
    @FXML
    TextArea textArea;

    @FXML
    private ListView<String> messages;

    @FXML
    Text onlineUsersCount;

    @FXML
    Button sendButton;

    private Timeline poller;

    @FXML
    private void initialize() {
        // Poll the received queue 10 times/second (every 100ms)
        poller = new Timeline(new KeyFrame(Duration.millis(100), e -> drainIncomingMessages()));
        poller.setCycleCount(Timeline.INDEFINITE);
        poller.play();
        if(App.connectionInfo.getUsername().equalsIgnoreCase("")){
            sendButton.setDisable(true);
            textArea.setDisable(true);
        }
    }
    @FXML
    private void onSend(){
        String msg = textArea.getText();
        textArea.setText("");
        App.serverConnection.appendSentMessage(msg);
    }

    @FXML
    private void onLeave(){
        try{
            Parent mainRoot = FXMLLoader.load(
                    getClass().getResource("/ma/aui/ghali/MainView.fxml")
            );
            onlineUsersCount.getScene().setRoot(mainRoot);
            App.serverConnection.disconnect();
            stop();
            App.serverConnection = null;
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    private void drainIncomingMessages() {
        // Get all new messages from the network queue (you need to implement this)
        java.util.List<String> newMsgs = App.serverConnection.drainReceivedMessages();

        if (newMsgs.isEmpty()) return;

        for(String message: newMsgs){
            if(message.startsWith("#")){
                String[] parts = message.split("#");
                message = parts[2];
                this.onlineUsersCount.setText(parts[1]);
            }
            messages.getItems().add(message);
        }
        messages.scrollTo(messages.getItems().size() - 1);
    }

    public void stop() {
        if (poller != null) poller.stop();
    }

}
