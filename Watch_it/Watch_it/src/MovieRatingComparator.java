import java.util.Comparator;
public class MovieRatingComparator implements Comparator<Movie>{
    public int compare(Movie Movie1,Movie Movie2){
        //If Movie2.getRating() is greater than Movie1.getRating(), Double.compare() returns a positive value.
        return Double.compare(Movie2.getRating(), Movie1.getRating());
    }
}
