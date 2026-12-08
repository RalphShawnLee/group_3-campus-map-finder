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
        map.print();
        while (true) {
            IO.println();
            IO.println("1 List places A-Z");
            IO.println("2 Search a place");
            IO.println("3 Find route");
            IO.println("4 Exit");
            String choice = IO.readln("Choice: ");
            if (choice == null || choice.strip().equals("4")) {
                IO.println("Goodbye.");
                return;
            }
            switch (choice.strip()) {
                default -> IO.println("Invalid choice, enter 1-4.");
                case "1" -> listPlaces(map);
                case "2" -> searchPlace(map);
                case "3" -> findRoute(map);
            }
        }
    }
    static void listPlaces(CampusMap map) {
        for (String name : MapAlgorithms.sortedPlaces(map)) {
            IO.println(name);
        }
    }
    static void searchPlace(CampusMap map) {
        String name = IO.readln("Place name: ");
        int i = name == null ? -1 : map.find(name.strip());
        if (i == -1) {
            IO.println("Place not found: " + name);
            return;
        }
        map.printNeighbours(i);
    }
        static void findRoute(CampusMap map) {
        String from = IO.readln("Start: ");
        String to = IO.readln("Destination: ");
        int a = from == null ? -1 : map.find(from.strip());
        int b = to == null ? -1 : map.find(to.strip());
        if (a == -1) {
            IO.println("Place not found: " + from);
        } else if (b == -1) {
            IO.println("Place not found: " + to);
        } else if (a == b) {
            IO.println("You are already at " + map.places[a] + ".");
        } else {
            String path = MapAlgorithms.route(map, a, b);
            IO.println(path == null
                    ? "No route from " + map.places[a] + " to " + map.places[b] + "."
                    : path);
        }
    }
}
