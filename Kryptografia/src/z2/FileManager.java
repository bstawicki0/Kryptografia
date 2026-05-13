package z2;
import java.io.*;

public class FileManager {

    public static void saveToFile(String filename, byte[] data) throws IOException {
        FileOutputStream fos = new FileOutputStream(filename);
        fos.write(data);
        fos.close();
    }

    public static byte[] readFromFile(String filename) throws IOException {
        FileInputStream fis = new FileInputStream(filename);
        byte[] data = fis.readAllBytes();
        fis.close();
        return data;
    }
}