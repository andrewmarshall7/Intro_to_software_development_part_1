import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Program {
    public static void log(String msg) throws IOException {
        File file = new File("log45.txt");
        FileReader fr = new FileReader(file);
        int c = fr.read(); 	// try to read a single
        fr.close();
    }
}
