
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

class FileHandlingDemo {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("student.txt");

            fw.write("Name: Nishant Batwal\n");
            fw.write("Roll No: 101\n");
            fw.write("Marks: 85");

            fw.close();

            System.out.println("Data written successfully.");

            FileReader fr = new FileReader("student.txt");

            int ch;

            System.out.println("\nReading File Content:");

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

            fr.close();

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}
