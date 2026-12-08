import java.io.IOException;
import java.nio.file.Path;
public class Main {
    public static void main(String[] args) {
        CampusMap map;
        try {
            map = CampusMap.load(Path.of(args.length > 0 ? args[0] : "campus_map.txt"));
        } catch (IOException e) {
            IO.println("Error: " + e.getMessage());
            return;
        }

    }
}
