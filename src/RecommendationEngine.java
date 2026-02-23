import java.util.*;

public class RecommendationEngine {

    public static List<String> recommendSongs(String mood) {

        if (mood.equals("Happy")) {
            return SongDatabase.getHappySongs();
        }
        else if (mood.equals("Sad")) {
            return SongDatabase.getSadSongs();
        }
        else if (mood.equals("Chill")) {
            return SongDatabase.getChillSongs();
        }
        else if (mood.equals("Energetic")) {
            return SongDatabase.getEnergeticSongs();
        }
        else {
            return Arrays.asList("No songs found.");
        }
    }
}