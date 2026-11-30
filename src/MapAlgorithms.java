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
}
