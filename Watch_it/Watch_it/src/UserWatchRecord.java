import java.time.LocalDate;
public class UserWatchRecord {
    int userID;
    Movie movie;
    LocalDate dateOfWatching;
    UserRating rating;

    UserWatchRecord(int userID, Movie movie, LocalDate dateOfWatching, UserRating rating){
        this.userID = userID;
        this.movie = movie;
        this.dateOfWatching = dateOfWatching;
        this.rating =rating;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}