import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.*;

public class User {
    //attributes
    protected static int userCount = 0;
    private int ID;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String password;
    private int watchedMovies = 0;
    //class subscription
    protected Subscription plan;
    //array list for list of favourite movies
    protected List<Movie> favourites = new ArrayList<>();
    //array list for watch history
    protected List<UserWatchRecord> watchHistory = new ArrayList<>();


    //these constructors should be called in Sign up
    //Class parameterized constructor
    public User (String firstName, String lastName, String email, String username, String password, Subscription plan) {
        this.ID = FileHandler.getUsers().size()+1;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.plan = plan;
    }
    public User(){

    }
    //getter and setter for userCount
    public static int getUserCount() {
        return userCount;
    }

    public static void setUserCount(int userCount) {
        User.userCount = userCount;
    }

    //getter and setter for ID
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    //getter and setter for watchedMovies
    public int getWatchedMovies() {
        return watchedMovies;
    }

    public void setWatchedMovies(int watchedMovies) {
        this.watchedMovies = watchedMovies;
    }

    //getter and setter for first name
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    //getter and setter for last name
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    //getter and setter for email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //getter and setter for username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    //getter and setter for password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    //getter and setter for plan
    public Subscription getPlan() {
        return plan;
    }

    public void setPlan(Subscription plan) {
        this.plan = plan;
    }

    //getter and setter for favourites
    public List<Movie> getFavourites() {
        return favourites;
    }

    public void setFavourites(List<Movie> favourites) {
        this.favourites = favourites;
    }

    //getter and setter for watch history
    public List<UserWatchRecord> getWatchHistory() {
        return watchHistory;
    }

    public void setWatchHistory(List<UserWatchRecord> watchHistory) {
        this.watchHistory = watchHistory;
    }

    //Method to display user details
    @Override
    public String toString() {
        return "User Data: \nName: " + getFirstName() + " " + getLastName() + "\nEmail: " + getEmail() + "\nUsername: " + getUsername();
    }

    //create method to add movies to watch list (favourites)
    public void addToFavourites(Movie favMovie){
        if (favMovie == null) {
            throw new IllegalArgumentException("Movie cannot be null.");
        }
        favourites.add(favMovie);
    }

    //add to watch history
    public int addToHistory(Movie watched_movie){
        Scanner scanner = new Scanner(System.in);
        UserWatchRecord watchedMovie;
        UserRating movieRate;

        int rate;
        if (watched_movie == null) {
            throw new IllegalArgumentException("Movie cannot be null.");
        } else{
            System.out.println("Please rate the movie! (press 1 to continue or 0 to cancel)");
            Double choice = scanner.nextDouble();

            if (choice == 1){
                System.out.print("Please enter the rate (from 1 to 5): ");
                rate = scanner.nextInt();
                movieRate = new UserRating(this.getID(), watched_movie.getMovieId(), rate);
            } else{
                movieRate = new UserRating();
            }
            movieRate.setUserId(this.getID());
            watchedMovie = new UserWatchRecord(movieRate.getUserId(), watched_movie, LocalDate.now(), movieRate);
        }
        //checking limit before adding to watch history
        if(this.getPlan() instanceof Basic)
        {
            if(getWatchedMovies()<Basic.b_movieLimitNo) {
                watchHistory.add(watchedMovie);
                watchedMovies++;
                watchedMovie.movie.increment_no_of_watches();
            }
        } else if (this.getPlan() instanceof Standard) {
            if(getWatchedMovies()<Standard.s_movieLimitNo){
                watchHistory.add(watchedMovie);
                watchedMovies++;
                watchedMovie.movie.increment_no_of_watches();
            }
        } else if (this.getPlan() instanceof Premium) {
            if(getWatchedMovies()<Premium.p_movieLimitNo){
                watchHistory.add(watchedMovie);
                watchedMovies++;
                watchedMovie.movie.increment_no_of_watches();
            }
        }

        return watchedMovies;
    }

    //display watch history
    public void displayWatchHistory(){
        try {
            if (watchHistory.isEmpty()) {
                System.out.println("You haven't watched any movies yet.");
            } else {
                System.out.println("Your Watch History:");
                for (UserWatchRecord watchedMovie : watchHistory) {
                    System.out.println(watchedMovie.movie.getTitle());
                }
            }
        } catch (Exception e) {
            System.out.println("Error displaying watch history: " + e.getMessage());
        }
    }

    //display favourites
    public void displayFavourites(){
        try {
            if (favourites.isEmpty()) {
                System.out.println("You haven't added any movies to your favorites yet.");
            } else {
                System.out.println("Your Favorites:");
                for (Movie movie : favourites) {
                    System.out.println(movie.getTitle());
                }
            }
        } catch (Exception e) {
            System.out.println("Error displaying favorites: " + e.getMessage());
        }
    }

    //Update user attributes
    public void updateUserData(MovieManager manager){
        int choice;
        char decision;

        do {

            do {

                System.out.println("What would you like to update?");
                System.out.println("1. First Name");
                System.out.println("2. Last Name");
                System.out.println("3. Email Address");
                System.out.println("4. Username");
                System.out.println("5. Password");
                System.out.println("6. Subscribed Plan");
                System.out.println("7. Edit Favourites List");
                System.out.println("8. Delete Watch History");
                System.out.println("9. Display Favourites");
                System.out.println("10.Display Watch History");
                System.out.print("Choose a number from the previous list: ");

                Scanner scanner = new Scanner(System.in);
                choice = scanner.nextInt();

                switch (choice){
                    case 1:
                        System.out.println("Update your first name: ");
                        firstName = scanner.nextLine();
                        break;
                    case 2:
                        System.out.println("Update your last name: ");
                        lastName = scanner.nextLine();
                        break;
                    case 3:
                        //should validate email address format
                        System.out.println("Update your email: ");
                        email = scanner.nextLine();
                        break;
                    case 4:
                        //validate username is unique
                        System.out.println("Update your username: ");
                        username = scanner.nextLine();
                        while(!(SignUp.validateUsername(username))){
                            System.out.println("Username taken! Choose another username: ");
                            username = scanner.nextLine();
                        }
                        break;
                    case 5:
                        //should validate password format
                        System.out.println("Update your password: ");
                        password = scanner.nextLine();
//                        while (!(SignUp.isValidPassword(password))) {
//                            System.out.println("Password is too weak. It must contain at least 8 characters, including at least one uppercase letter, one lowercase letter, one number, and one special character.");
//                            System.out.println("Please re-enter your password: ");
//                            password = scanner.nextLine();
//                        }
                        break;
                    case 6:
                        //renew plan (from subscription)
                        plan.renewSubscription();
                        break;
                    case 7:
                        //call the delete or add movie to list (from movie)
                        int favouritesUpdateChoice;
                        do {
                            System.out.println("Press 1 to add to favourites.");
                            System.out.println("Press 2 to delete from favourites.");
                            System.out.print("Your choice: ");
                            favouritesUpdateChoice = scanner.nextInt();

                            switch (favouritesUpdateChoice){
                                case 1:
                                    System.out.println("What is the name of the movie you would like to add to favourites?");
                                    String movieToAdd = scanner.nextLine();
                                    //search for movie then add it to list
                                    favourites.add(manager.searchMovieByName(movieToAdd));
                                    System.out.println("Movie added to favourites.");
                                    break;
                                case 2:
                                    System.out.println("What is the name of the movie you would like to delete from favourites?");
                                    String movieToDelete = scanner.nextLine();
                                    //search for movie
                                    favourites.remove(manager.searchMovieByName(movieToDelete));
                                    System.out.println("Movie removed from favourites.");
                                    break;
                                default:
                                    System.out.println("Invalid choice! Please enter another number from the previous list.");
                            }
                        } while(favouritesUpdateChoice != 1 && favouritesUpdateChoice != 2);
                        break;
                    case 8:
                        //delete all movies in array list of watch history
                        watchHistory.clear();
                        System.out.println("Watch History Deleted!");
                        break;
                    case 9:
                        System.out.println("Displaying Favourite Movies");
                        for (Movie movies: favourites){
                            movies.display_movie_data();
                        }
                        break;
                    case 10:
                        System.out.println("Displaying Watch History");
                        for (UserWatchRecord watchedMovie: watchHistory){
                            watchedMovie.movie.display_movie_data();
                        }
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter another number from the previous list.");
                }
            } while (!(choice>=1 && choice<=7));

            System.out.println("Do you need to update anything else? (y/n): ");
            Scanner scanner = new Scanner(System.in);
            do {
                decision = scanner.next().charAt(0);
                System.out.println("Invalid input! Enter 'y' or 'n': ");
            } while(decision != 'y' && decision != 'n');

        } while(decision == 'y');

        System.out.println("Update complete!");
    }



    //RECOMMENDATIONS
    public List<Movie> recMovies(List<Movie> availableMovies) {
        // Step 1: Analyze genres and cast in watch history
        Map<String, Integer> genreFrequency = new HashMap<>();
        Map<String, Integer> castFrequency = new HashMap<>();

        // Loops through each movie in the user's watch history
        for (UserWatchRecord watchedMovie : watchHistory) {
            // Inner loop for genre (if movie.getGenre() returns a List<String>)
            // Assuming getGenre() returns a comma-separated string like "Action,Adventure,Drama"
            for (String genre : watchedMovie.movie.getGenre().split(",")) {
                genre = genre.trim();  // Optional: to remove any leading/trailing spaces
                genreFrequency.put(genre, genreFrequency.getOrDefault(genre, 0) + 1);
            }
            // Inner loop to iterate through each cast member (use get_full_name instead of getName)
            for (Cast actor : watchedMovie.movie.getCast()) {
                String actorName = actor.getFullName();  // Use get_full_name() instead of getName()
                castFrequency.put(actorName, castFrequency.getOrDefault(actorName, 0) + 1);
            }
        }

        // Step 2: Sort genres and cast by frequency
        List<String> favoriteGenres = sortByValueDescending(genreFrequency);
        List<String> favoriteActors = sortByValueDescending(castFrequency);

        // Step 3: Recommend movies
        List<Movie> recommendations = new ArrayList<>();
        for (Movie movie: availableMovies) {
            // Check if any genre matches the favorite genres (assuming movie.getGenre() returns a List<String>)
            boolean matchesGenre = favoriteGenres.contains(movie.getGenre());
            // Check if any actor matches the favorite actors (assuming movie.getCast() returns a List<Cast>)
            boolean matchesCast = movie.getCast().stream().anyMatch(actor -> favoriteActors.contains(actor.getFullName()));

            if (matchesGenre || matchesCast) {
                recommendations.add(movie);
            }
        }

        return recommendations;
    }

    // Method to sort the map by value in descending order
    public static List<String> sortByValueDescending(Map<String, Integer> map) {
        // Create a list from the map's entry set
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());

        // Sort the list by values in descending order
        entryList.sort((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));

        // Extract the keys into a new list
        List<String> sortedKeys = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            sortedKeys.add(entry.getKey());
        }

        return sortedKeys;
    }

    // Display the movie recommendations
    public void displayRecommendations(List<Movie> availableMovies) {
        System.out.println("Recommended movies :");
        List<Movie> recommendations = recMovies(availableMovies);
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available, try adding more movies to your watch history!");
        } else {
            for (int i = 0; i < recommendations.size(); i++) {
                Movie movie = recommendations.get(i);
                System.out.println((i + 1) + " " + movie.getTitle() + " - " + String.join(", ", movie.getGenre()));
            }
   }
}

    public boolean hasWatchedMovie(Movie movie) {
        for (UserWatchRecord record : watchHistory) {
            if (record.movie.getMovieId() == movie.getMovieId()) {
                return true; // Movie is already in watch history
            }
        }
        return false; // Movie not found in watch history
    }



}
