public class MapAlgorithms {
    static String[] sortedPlaces(CampusMap map) {
        String[] sorted = new String[map.placeCount];
        for (int i = 0; i < map.placeCount; i++) {
            sorted[i] = map.places[i];
        }
        for (int end = map.placeCount - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (sorted[i].compareTo(sorted[i + 1]) > 0) {
                    String temporary = sorted[i];
                    sorted[i] = sorted[i + 1];
                    sorted[i + 1] = temporary;
                }
            }
        }
        return sorted;
    }
    static String route(CampusMap map, int start, int goal) {
        int[] queue = new int[map.placeCount];
        int[] parent = new int[map.placeCount];
        boolean[] visited = new boolean[map.placeCount];
        for (int i = 0; i < map.placeCount; i++) {
            parent[i] = -1;
        }
        int head = 0;
        int tail = 0;
        queue[tail++] = start;
        visited[start] = true;
        while (head < tail) {
            int current = queue[head++];
            if (current == goal) {
                break;
            }
            for (int j = 0; j < map.placeCount; j++) {
                if (map.connected[current][j] && !visited[j]) {
                    visited[j] = true;
                    parent[j] = current;
                    queue[tail++] = j;
                }
            }
        }
        if (!visited[goal]) {
            return null;
        }
        String path = map.places[goal];
        int steps = 0;
        for (int p = parent[goal]; p != -1; p = parent[p]) {
            path = map.places[p] + " -> " + path;
            steps++;
        }
        return path + " (" + steps + (steps == 1 ? " step)" : " steps)");
    }
}
