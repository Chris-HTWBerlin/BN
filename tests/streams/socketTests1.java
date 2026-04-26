package streams;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class socketTests1 {
    @Test
    public void writeAndRead(){

        try{
            Socket socket = new Socket("localhost", 7777);
            InputStream is = socket.getInputStream();

            byte b = -1;


            OutputStream os = socket.getOutputStream();
            os.write(b);
            os.flush();

            int a = is.read();
            System.out.println((byte)a);



        } catch (UnknownHostException e) {
            throw new RuntimeException(e);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
