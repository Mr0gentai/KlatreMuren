//import itumulator.executable.Program;
import java.io.FileNotFoundException;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        String week = "week-1"; // Change this to the week you want to run.
        String fileToRead = "t1-2a.txt"; // Change this to the file you want to read.

        FileReader reader = new FileReader();
        Path filePath = args.length > 0
                ? Path.of(args[0])
                : Path.of("Import", week, fileToRead);
        reader.readFile(filePath.toString());

    }
}