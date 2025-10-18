import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class MovieManager {
    Scanner scanner = new Scanner(System.in);
    private List<Movie> movies = new ArrayList<>();
    private List<Director> directors = new ArrayList<>();
    private List<Cast>casts=new ArrayList<>();
    //(1) getters and setters to the list of movies
    public void set_list_of_movies(List<Movie> movies) {
        this.movies = movies;
    }
    public List<Movie> get_list_of_movies() {
        return movies;
    }

    public List<Cast> getCasts() {
        return casts;
    }
    public void setCasts(List<Cast> casts) {
        this.casts = casts;
    }
    public List<Director> getDirectors() {
        return directors;
    }
    public void setDirectors(List<Director> directors) {
        this.directors = directors;
    }
    //(2)//////////////////////////////////////////////////////////////////////////////////////
    //method that takes the movie data and sort them according to rating then display top_10
    public void display_top_rated() {
        Collections.sort(movies, new MovieRatingComparator());
        //I need to display top 10 but if list contain less than 10 then I need to display maxIndex
        int maxIndex = Math.min(10, movies.size() - 1);
        for (int i = 0; i < maxIndex; i++) {
            movies.get(i).display_movie_data_with_cast();
        }
    }

    //(3)///////////////////////////////////////////////////////////////////////////////////////////
    //method to display top 10 watched movies by all its data
    public void DisplayTopWatched() {
        List<Movie> sortedMovies = movies.stream()
                .sorted((m1, m2) -> Integer.compare(m2.getNoOfWatches(), m1.getNoOfWatches()))//in the compare I have switched arguments in order to sort descendingly
                .collect(Collectors.toList());//used collect in order to convert to list so I can be able to access tha list later on
        if (sortedMovies.isEmpty()) {
            System.out.println("No movies available to display.");
        } else {
            System.out.println("Top 10 movies:");
            sortedMovies.stream()
                    .limit(10) // this to Limit to top 10 movies
                    .forEach(movie -> movie.display_movie_data_with_cast());
        }
    }

    //(4)///////////////////////////////////////////////////////////////////////////////////////////
    //this method to display movie by specific filter
    //example display_filtered_movies(movies, "English", 4.0, 120);
    /*this will display the all movies which its language is english and all movies that has rating>4 and all movies
    that hase duration less than or equal 120*/
    public void display_filtered_movies(String language, double MinRating, double MaxDuration) {
        List<Movie> filteredMovies = movies.stream().
                filter(movie -> language == null || movie.getLanguages().equalsIgnoreCase(language)).
                filter(movie -> MinRating == 0 || movie.getRating() >= MinRating).
                filter(movie -> MaxDuration == 0 || movie.getDuration() <= MaxDuration).collect(Collectors.toList());
        if (filteredMovies.isEmpty()) {
            System.out.println("No movies match this criteria.");
        } else {
            filteredMovies.forEach(movie -> System.out.println("Movie Title:" + movie.getTitle() + "Languages:" + movie.getLanguages() +
                    "Rating:" + movie.getRating() + "Duration" + movie.getDuration()));
        }
    }

    //(5)//////////////////////////////////////////////////////////////////////////////////////////////
    //method to display to 10 recent movies by all its data (and by sorting by dat)
    public void getTopRecentMovies() {
        // Sort movies by release date in descending order (most recent first)
        List<Movie> sortedMovies = movies.stream()
                .sorted((m1, m2) -> m2.getReleaseDate().compareTo(m1.getReleaseDate()))
                .collect(Collectors.toList());//to convert to a list in order to be able to display

        // Print the top 10 recent movies
        if (sortedMovies.isEmpty()) {
            System.out.println("No movies available to display.");
        } else {
            System.out.println("Top recent movies:");
            sortedMovies.stream()
                    .limit(10) // Display top 10 recent movies
                    .forEach(movie -> movie.display_movie_data_with_cast());
        }
    }

    //(6)///////////////////////////////////////////////////////////////////////////////////////////////
    //a method that allows the user to search by castName
    //this method takes the firstname or lastname or fullName of the cast
    public List<Movie> SearchMovieByCast(String CastName) {
        //this to Insure that I am searching by lowercase names
        String lower_case_Name = CastName.toLowerCase();
        return movies.stream().filter(movie -> movie.getCast().stream().
                //Checks if any cast member's full name contains the search term
                        anyMatch(cast -> cast.getFullName().toLowerCase().contains(lower_case_Name))).toList();
    }

    //(7)////////////////////////////////////////////////////////////////////////////////////////////////////////
    //this is a method to SearchMovie by director name
    //this method takes the firstname or lastname or fullName of the cast
    public List<Movie> SearchMovieByDirector(String DirectorName) {
        //this to insure that I am searching by lowercase names
        String lower_case_Name = DirectorName.toLowerCase();
        return movies.stream()
                .filter(movie -> movie.getDirector().get_full_name().toLowerCase().
                        contains(lower_case_Name)).toList();
    }

    //(8)////////////////////////////////////////////////////////////////////////////////////////////////////////
    //a method to search movie by name, and it throws a NoSuchElementException because the method may return null
    public Movie searchMovieByName(String name)  {
        //findFirst to return the first matching movie
        return movies.stream().filter(movie -> movie.getTitle().toLowerCase().equalsIgnoreCase(name)).findFirst().orElse(null);
        //orElse(null) to return null if not found
    }

    //(9)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //method to search by id of the movie case of movie Id might be send a negative value is handled in the userRating class
    public Movie getMovieById(int MovieId) {
        //.findFirst() to return an element not a stream
        return movies.stream().filter(movie -> movie.getMovieId() == MovieId).findFirst().orElse(null);
    }
    //(10)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //A method to add a new movie to my list
    public void addNewMovie() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter movie name :");
        String title = scanner.nextLine();
        System.out.print("Enter movie genre :");
        String genre = scanner.nextLine();
        System.out.print("Enter movie language :");
        String language = scanner.nextLine();
        System.out.print("Enter movie release date (YYYY-MM-DD): ");
        LocalDate releaseDate = null;

        while (releaseDate == null) {
            String dateInput = scanner.nextLine();
            try {
                // Parse the input into a LocalDate
                releaseDate = LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
                // Handle invalid date format
                System.out.println("Invalid date format. Please enter the date in YYYY-MM-DD format:");
            }
        }
        System.out.println("Enter movie duration :");
        double duration = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter movie country :");
        String country = scanner.nextLine();
        System.out.print("Enter movie budget :");
        double budget = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter movie poster url :");
        String poster_url = scanner.nextLine();
        System.out.print("Enter movie revenue :");
        double revenue = scanner.nextDouble();
        scanner.nextLine();
        Movie movie=new Movie(title,genre,language,releaseDate,duration,country,budget,poster_url,revenue);
        movie.setMovieId(movies.size()+1);
        System.out.print("Enter movie Director full name:");
        String name=scanner.nextLine();
        if (getDirectorByName(name)==null){
            addDirector(movie);
        }
        else{
            Director director=getDirectorByName(name);
            movie.setDirector(director);
        }
        System.out.print("Enter movie Cast");
        addCast(movie);
        movies.add(movie);
    }

    //(11)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //initial implementation to recommendations
    public List<Movie> getRecommendationsByGenre(String genre) {
        List<Movie> recommendations = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.getGenre().equals(genre)) {
                recommendations.add(movie);
            }
        }
        return recommendations;
    }

    //(12)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //A method to display all the movies to the user by all its data
    public void display_movies() {
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }
        System.out.println("Available Movies:");
        for (Movie movies : movies) {
            movies.display_movie_data_with_cast();
        }
    }

    //(13)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //this is a method that takes that take rating from the user (id of the user is sent) then search by title and set rating in the movie data
    public void take_rating(int userId) {
        this.display_movies();
        System.out.println("Enter the name of the movie you want to rate: ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        try {
            Movie movie = this.searchMovieByName(name);
            System.out.println("Enter your rating (1-5):");
            int rating = scanner.nextInt();
            try {
                UserRating userRating = new UserRating(movie.getMovieId(), userId, rating);
                movie.add_user_rating(userRating);
                System.out.println("Rating added successfully!");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (NoSuchElementException e) {
            System.out.println("NO such movie found!!");
        }
    }
    //(14)////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //A method to ask the user if he would like to continue updating
    private boolean askToContinue(Scanner scanner) {
        while (true) {
            try {
                System.out.print("\nUpdate something else? (1: Yes, 2: No): ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 1) return true;
                if (choice == 2) return false;
                System.out.println("Please enter 1 or 2");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }
    //(15)////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //main method to update movie(calls smaller methods)
    public void updateMovie() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the title of the movie to update: ");
        String movieTitle = scanner.nextLine();
        Movie movieOpt = searchMovieByName(movieTitle);
        if (movieOpt == null) {
            System.out.println("Movie not found!");
            return;
        }
        boolean continueUpdating = true;
        //IF MOVIE IS FOUND ENTER LOOP TO UPDATE MOVIE INFO
        while (continueUpdating) {
            displayUpdateMenu(); //METHOD TO DISPLAY UPDATE MENU
            try {
                int choice = getValidNumberInput(scanner, "Enter your choice (1-9): ", 1, 9); // SEND STHIS TO A METHOD TO MAKE SURE THAT THE USER INPUT IS VALID
                movieOpt.updateMovieField(choice, scanner,this); //CALLS SPECIFIC METHODS TO UPDATE FIELDS BASED ON USERS CHOICE
                movieOpt.display_movie_data_with_cast();//METHOD TO DISPLAY MOVIE DATA
                continueUpdating = askToContinue(scanner); //METHOD TO CHECK WHETHER USER WANTS TO CONTINUE UPDATING
            } catch (Exception e) {
                System.out.println("Error during update: " + e.getMessage());
            }
        }
    }
    //(16)////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void displayUpdateMenu() {
        System.out.println("\nUpdate Options:");
        System.out.println("1. Title");
        System.out.println("2. Director");
        System.out.println("3. Duration");
        System.out.println("4. Country");
        System.out.println("5. Genre");
        System.out.println("6. Release Date");
        System.out.println("7. Cast");
        System.out.println("8. Languages");
        System.out.println("9. Budget");
    }
    //(17)////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static int getValidNumberInput(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int input = scanner.nextInt();
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.printf("Please enter a number between %d and %d%n", min, max);
            } catch (NumberFormatException e) {//NumberFormatException extends IllegalArgumentException
                System.out.println("Please enter a valid number");
            }
        }
    }
    //(18)////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //This method search by name of director in order to use it in searching in the read movie from file
    public Director getDirectorByName(String name) {
        return directors.stream()
                .filter(director -> director.get_full_name().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null); // Returns the first match or null if not found
    }
    //(19)////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //This method search by name of cast in order to use it in the method read cast from file
    public Cast getCastByName(String name){
        return casts.stream()
                .filter(cast -> cast.getFullName().equalsIgnoreCase(name))
                .findFirst().orElse(null);// Returns the first match or null if not found
    }
    //(20)//////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //This method to add a create a new object of director
    public void addDirector(Movie movie) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for director details
        System.out.println("Enter Director's First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Enter Director's Last Name:");
        String lastName = scanner.nextLine();

        System.out.println("Enter Director's Date of Birth (YYYY-MM-DD):");
        LocalDate dateOfBirth = null;
        while (dateOfBirth == null) {
            try {
                String dobInput = scanner.nextLine();
                dateOfBirth = LocalDate.parse(dobInput); // Parse the input into a LocalDate
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please enter again (YYYY-MM-DD):");
            }
        }

        System.out.println("Enter Director's Gender:");
        String gender = scanner.nextLine();

        System.out.println("Enter Director's Nationality:");
        String nationality = scanner.nextLine();

        System.out.println("Enter Director's Social Media Link:");
        String socialMediaLink = scanner.nextLine();

        // Create new Director object
        Director newDirector = new Director(firstName, lastName,dateOfBirth, gender,nationality, socialMediaLink);

        // Add the new Director object to the list
        directors.add(newDirector);
        newDirector.addMovieToList(movie);
        movie.setDirector(newDirector);
        System.out.println("Director " + firstName + " " + lastName + " has been added successfully!");
    }

    // Method to add cast members to the movie
    public void addCast(Movie movie) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            // Ask for the cast member's details
            System.out.println("\nEnter details for a new cast member:");

            System.out.print("First Name: ");
            String firstName = scanner.nextLine().trim();

            System.out.print("Last Name: ");
            String lastName = scanner.nextLine().trim();

            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Role: ");
            String role = scanner.nextLine().trim();

            System.out.println("Enter Actor's Date of Birth (YYYY-MM-DD):");
            LocalDate dateOfBirth = null;
            while (dateOfBirth == null) {
                try {
                    String dobInput = scanner.nextLine();
                    dateOfBirth = LocalDate.parse(dobInput); // Parse the input into a LocalDate
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format. Please enter again (YYYY-MM-DD):");
                }
            }
            System.out.print("Gender: ");
            String gender = scanner.nextLine().trim();

            System.out.print("Nationality: ");
            String nationality = scanner.nextLine().trim();

            System.out.print("Social Media Handles (comma separated): ");
            String socialMediaInput = scanner.nextLine().trim();

            Cast cast=getCastByName(firstName+lastName);
            if (cast==null){
                Cast newCast = new Cast(firstName, lastName, dateOfBirth, gender, nationality,socialMediaInput);
                movie.getCast().add(newCast);
                System.out.println("Added cast member: " + newCast.getFullName());
                casts.add(newCast);
                newCast.addMovieToList(movie);
            }
            else{
                boolean isExistingCast = false;
                for (Cast member : movie.getCast()) {
                    if (member.getFullName().equals(cast.getFullName())) {
                        isExistingCast = true;
                        break;
                    }
                }
                if(!isExistingCast){
                    movie.getCast().add(cast);
                    cast.addMovieToList(movie);
                    System.out.println("Added cast member: " + cast.getFullName());
                }
                else{
                    System.out.println("This Cast member already exist in the movie list");
                }
            }
            // Ask if the user wants to add another cast member
            System.out.print("Do you want to add another cast member? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("n")) {
                break;  // Exit the loop if the user chooses "n"
            } else if (!response.equals("y")) {
                System.out.println("Invalid response. Exiting...");
                break;  // Exit the loop for any invalid response
            }
        }
    }
    //This method to delete a movie by its title
    public void deleteMovieByTitle(String movieTitle) {
        // Find the movie to delete
        Movie movieToDelete = movies.stream()
                .filter(movie -> movie.getTitle().equalsIgnoreCase(movieTitle))
                .findFirst()
                .orElse(null);

        if (movieToDelete != null) {
            // Notify the related director and cast (if they exist and are properly linked)
            if (movieToDelete.getDirector() != null && movieToDelete.getDirector().getMovies().contains(movieToDelete)) {
                movieToDelete.getDirector().removeMovie(movieToDelete);
            }

            if (movieToDelete.getCast() != null) {
                for (Cast castMember : movieToDelete.getCast()) {
                    if (castMember.getCastMovies().contains(movieToDelete)) {
                        castMember.removeMovie(movieToDelete);
                    }
                }
            }

            // Remove movie from the global list
            if (movies.contains(movieToDelete)) {
                movies.remove(movieToDelete);
                System.out.println("Movie '" + movieTitle + "' has been deleted.");
            } else {
                System.out.println("Movie '" + movieTitle + "' was not found in the global movie list.");
            }
        } else {
            System.out.println("Movie '" + movieTitle + "' not found.");
        }
    }

    public void manageMovies() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Manage Movies:\n");
            System.out.println("1. Add Movie\n");
            System.out.println("2. Delete Movie\n");
            System.out.println("3. Update Movie\n");
            System.out.println("4. View All Movies\n");
            System.out.println("5. Back to Dashboard\n");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer

            switch (choice) {
                case 1:
                    addNewMovie();  // Add movie
                    break;
                case 2:
                    System.out.println("Enter Movie Name: ");
                    String movieTitle=scanner.nextLine();
                    deleteMovieByTitle(movieTitle); // Delete movie
                    break;
                case 3:
                    updateMovie();  // Update movie
                    break;
                case 4:
                    display_movies();  // View all movies
                    break;
                case 5:
                    return; // Exit to the dashboard
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public void manageCastAndDirector(Movie movie){
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Manage Cast and Director:\n");
            System.out.println("1. Add Cast\n");
            System.out.println("2. Add Director\n");
            System.out.println("4. View All Cast\n");
            System.out.println("5. Back to Dashboard\n");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer

            switch (choice) {
                case 1:
                    addCast(movie);
                    break;
                case 2:
                    addDirector(movie);
                    break;
                case 3:
                    System.out.println("Enter the name of the Actor: ");
                    String name=scanner.nextLine();
                    getCastByName(name);
                    break;
                case 4:
                    return; // Exit to the dashboard
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}