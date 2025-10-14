import java.util.HashMap;

public class MovieRatingsManager {
    static HashMap<String, HashMap<String, Integer>> allRatings = new HashMap<>();
    public static void addRating(String user, String movie, int rating){
        if (!allRatings.containsKey(user)){
            allRatings.put(user, new HashMap<String, Integer>());
        }
        HashMap<String, Integer> review = allRatings.get(user);
        review.put(movie, rating);
    }
}


