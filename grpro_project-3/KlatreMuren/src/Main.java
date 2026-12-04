//import itumulator.executable.Program;
import java.io.FileNotFoundException;
import java.io.File;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        FileReader reader = new FileReader();
        reader.readFile("Import\\week-1/t1-1a.txt");
    }
}