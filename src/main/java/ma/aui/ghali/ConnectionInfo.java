package ma.aui.ghali;

public class ConnectionInfo {

    private final String serverAddress;
    private final int serverPort;
    private final String username;


    public ConnectionInfo(String serverAddress, int serverPort, String username){
        this.serverAddress = serverAddress;
        this.serverPort = serverPort;
        this.username = username;
    }

    public int getServerPort() {
        return serverPort;
    }

    public String getServerAddress() {
        return serverAddress;
    }

    public String getUsername() {
        return username;
    }
}
