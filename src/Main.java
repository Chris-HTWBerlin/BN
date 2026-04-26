import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {
      /* byte[] readBuffer = new byte[100];

       try{
           String fileName = "testFile.txt";
           OutputStream os = new FileOutputStream(fileName);


           String someText = "Hallo";
           byte[] textAsByte = someText.getBytes();

           os.write(textAsByte);
           InputStream is = new FileInputStream(fileName);

           is.read(readBuffer);


           String readString = new String(readBuffer);
           System.out.println("read something: "+readString);


           DataOutputStream dos = new DataOutputStream(os);
           dos.writeInt(42);


           DataInputStream dis = new DataInputStream(is);
           int readIntValue = dis.readInt();
           System.out.println("read integer: "+readIntValue);

           PrintStream ps = new PrintStream(os);
           ps.println("Hello Stream");

           InputStreamReader isr = new InputStreamReader(is);
           BufferedReader br = new BufferedReader(isr);

           readString = br.readLine();
           System.out.println("read: "+readString);

           System.out.println("Bitte was eingeben:");
           isr = new InputStreamReader(System.in);
           br = new BufferedReader(isr);

           readString = br.readLine();
           System.out.println("las: "+readString);

       }catch(FileNotFoundException ex){
           System.err.println("couldn't open file - fatal");
           System.exit(0);
       }catch(IOException ex){
           System.err.println("couldn't write data - fatal");
           System.exit(0);
       }

       */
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