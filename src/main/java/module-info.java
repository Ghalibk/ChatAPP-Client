module ma.aui.ghali.chatapp {
    requires javafx.controls;
    requires javafx.fxml;

    // if you use networking etc, you usually don't need extra requires for java.base
    // If your controllers are in ma.aui.ghali:
    opens ma.aui.ghali to javafx.fxml;
    exports ma.aui.ghali;
}
