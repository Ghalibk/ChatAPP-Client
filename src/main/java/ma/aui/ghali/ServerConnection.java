package ma.aui.ghali;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ServerConnection extends Thread {

    private BufferedReader in;
    private BufferedWriter out;
    private Socket socket;
    private final List<String> sentQueue;
    private final List<String> receivedQueue;

    public ServerConnection(ConnectionInfo connectionInfo) {
        sentQueue = new ArrayList<>();
        receivedQueue = new ArrayList<>();
        try {
            Socket socket = new Socket(connectionInfo.getServerAddress(), connectionInfo.getServerPort());
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), "UTF-8")
            );
            BufferedWriter out = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream(), "UTF-8")
            );
            if(connectionInfo.getUsername().equalsIgnoreCase("")){
                out.write("readonly:" + connectionInfo.getUsername());
                out.flush();
            }else{
                out.write("username:" + connectionInfo.getUsername());
                out.flush();
            }

            this.socket = socket;
            this.in = in;
            this.out = out;
            this.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void run() {
        try {
            while (true) {
                if (!sentQueue.isEmpty()) {
                    String msg = sentQueue.getFirst();
                    out.write(msg);
                    out.flush();
                    sentQueue.removeFirst();
                    synchronized (receivedQueue) {
                        receivedQueue.add(App.connectionInfo.getUsername() + ": " + msg);
                    }
                }
                if (in.ready()) {
                    synchronized (receivedQueue) {
                        receivedQueue.add(in.readLine());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isConnected() {
        if (socket != null) {
            return socket.isConnected();
        } else {
            return false;
        }
    }

    public void appendSentMessage(String msg) {
        sentQueue.add(msg);
    }

    public List<String> drainReceivedMessages() {
        synchronized (receivedQueue) {
            if (receivedQueue.isEmpty()) return List.of();
            List<String> copy = new ArrayList<>(receivedQueue);
            receivedQueue.clear();
            return copy;
        }
    }

    public void disconnect() {
        try {
            socket.close();
            stopNow();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopNow() {
        interrupt();
    }
}
