
import java.io.IOException;

public class IOExceptionDemo {

    static void checkFile() throws IOException {
        throw new IOException("File not found!");
    }

    public static void main(String[] args) {

        try {
            checkFile();
        }
        catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
