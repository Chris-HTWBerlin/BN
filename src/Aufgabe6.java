import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Aufgabe6 {
    public static void main(String[] args){
        try {
            ServerSocket server = new ServerSocket(7777);
            Socket client = server.accept();

            InputStream in = client.getInputStream();

            int data = in.read();
            data++;

            OutputStream out = client.getOutputStream();
            out.write(data);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
