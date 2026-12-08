import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Input {

    public String text = new String();
    public ArrayList<String> lines = new ArrayList<String>();

    public Input(String filePath) {
        File inputFile = new File(filePath);

        try (Scanner myReader = new Scanner(inputFile)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                text = text.concat(line);
                lines.add(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            e.printStackTrace();
        }
    }
}