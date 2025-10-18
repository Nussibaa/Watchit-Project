import java.time.LocalDateTime;

public class UserRating {

    private int userId;
    private int movieId;
    private double rating;
    private LocalDateTime dateOfRating;

    public UserRating(){

    }
    // Constructor
    public UserRating(int userId, int movieId, double rating) {
        this.userId = validatePositive(userId, "User ID");
        this.movieId = validatePositive(movieId, "Movie ID");
        this.rating = validateRating(rating);
        this.dateOfRating = LocalDateTime.now(); // Current date and time
    }

    // Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = validatePositive(userId, "User ID");
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = validatePositive(movieId, "Movie ID");
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = validateRating(rating);
        this.dateOfRating = LocalDateTime.now(); // Update the date
    }

    public LocalDateTime getDateOfRating() {
        return dateOfRating;
    }

    // Methods
    public void updateRating(Double newRating) {
        this.rating = validateRating(newRating);
        this.dateOfRating = LocalDateTime.now(); // Update the date
    }

    @Override
    public String toString() {
        return "UserRating{" +
                "userId=" + userId +
                ", movieId=" + movieId +
                ", rating=" + rating +
                ", dateOfRating=" + dateOfRating +
                '}';
    }

    // Validation Helper Methods
    private int validatePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be positive.");
        }
        return value;
    }

    private double validateRating(double rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }
        return rating;
    }
}