import java.util.HashMap;

public class UserRatingsManager {
    String user;
    String movieName;
    int filmRating;
    HashMap<String, Integer> filmdetails = new HashMap<>();
    public UserRatingsManager(String user, String movieName, int filmRating) {
        this.user = user;
        this.movieName = movieName;
        this.filmRating = filmRating;
        filmdetails.put(movieName, filmRating);
    }
    public String getUserRating() {
        String reviews = "";
        for (String review : filmdetails.keySet()) {
            reviews += review + ": " + filmdetails.get(review);
        }
        return reviews;
    }
}
