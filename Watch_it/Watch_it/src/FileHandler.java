import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    MovieManager moviemanager;
    public static List<User> users = new ArrayList<>();

    //Getter and Setter to the list of users
    public static List<User> getUsers() {
        return users;
    }

    public static void addUser(User user) {
        users.add(user);
    }

    public FileHandler(MovieManager moviemanager) {
        this.moviemanager=moviemanager;
    }

    public void read(){
        readUsersFromFile();
        readCastFromFile();
        readDirectorsFromFile();
        readMoviesFromFile();
    }
    public void write(){
        writeMoviesToFile(moviemanager.get_list_of_movies());
        writeCastToFile(moviemanager.getCasts());
        writeDirectorsToFile(moviemanager.getDirectors());
        writeUsersToFile();
    }
    /////////////////////////////////METHODS////////////////////////////////////////////
    //(1)This method save movies to file
    public void writeMoviesToFile(List<Movie> movieList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("movies.txt"))) {
            for (Movie movie : movieList) {
                // Write movie attributes and references
                writer.write(movie.getMovieId() + "," +
                        movie.getTitle() + "," +
                        movie.getReleaseDate() + "," +
                        movie.getDuration() + "," +
                        movie.getGenre() + "," +
                        movie.getLanguages() + "," +
                        movie.getCountry() + "," +
                        movie.getBudget() + "," +
                        movie.getRevenue() + "," +
                        movie.getRating() + "," +
                        movie.getNoOfWatches());

                // Reference to Director ID
                writer.write("," + (movie.getDirector() != null ? movie.getDirector().get_full_name() : "null"));

                // Reference to Cast IDs
                writer.write(",[");
                for (Cast cast : movie.getCast()) {
                    writer.write(cast.getFullName() + ";");
                }
                writer.write("]");


                writer.write(",[");
                for (UserRating rating : movie.getRatings()) {
                    writer.write(rating.getRating() + ";");
                }
                writer.write("],");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //(2)This method will save cast data to cast file
    public void writeCastToFile(List<Cast> castList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("casts.txt"))) {
            for (Cast cast : castList) {
                writer.write(
                        cast.getFirstName() + "," +
                                cast.getLastName() + "," +
                                cast.getDateOfBirth() + "," +
                                cast.getGender() + "," +
                                cast.getNationality() + "," +
                                cast.getCastSocialMedia()
                );
                writer.write(",[");
                for (Movie cast_movies : cast.getCastMovies()) {
                    writer.write(cast_movies.getMovieId() + "," + cast_movies.getTitle()+","+";");
                }
                writer.write("],");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    //(3)this method will save cast data to director file
    public void writeDirectorsToFile(List<Director> directorList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("directors.txt"))) {
            for (Director director : directorList) {
                writer.write(
                        director.get_full_name() + "," +
                                director.getDateOfBirth() + "," +
                                director.getGender() + "," +
                                director.getNationality() + "," +
                                director.getSocialMediaLink()
                );
                // List of Movies Directed
                writer.write(",[");
                for (Movie movie : director.getMovies()) {
                    writer.write(movie.getMovieId() + "," + movie.getTitle()+","+";");
                }
                writer.write("],");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // (4) This method reads user data from the file
    public void readUsersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",", -1); // Split by commas, allowing empty fields

                // Create a new User object
                User user = new User();
                user.setID(Integer.parseInt(userData[0]));
                user.setFirstName(userData[1]);
                user.setLastName(userData[2]);
                user.setEmail(userData[3]);
                user.setUsername(userData[4]);
                user.setPassword(userData[5]);
                user.setWatchedMovies(Integer.parseInt(userData[6]));

                // Handle Subscription based on type
                Subscription subscription = null;
                String subscriptionType = userData[7]; // Subscription type from file

                // Instantiate the correct Subscription subclass
                switch (subscriptionType) {
                    case "Basic" -> subscription = new Basic();
                    case "Premium" -> subscription = new Premium();
                    case "Standard" -> subscription = new Standard();
                    case null, default -> System.out.println("Unknown subscription type: " + subscriptionType);
                }

                if (subscription != null) {
                    user.setPlan(subscription); // Set the correct subscription to the user
                }

                //read favourite movies
                List<Movie> favourites = new ArrayList<>();
                String favMoviesData = userData[8].replace("[", "").replace("]", "").trim();
                if (!favMoviesData.isEmpty()) {
                    String[] favMoviesArray = favMoviesData.split(";");
                    for (String favMovieData : favMoviesArray) {
                        String[] movieDetails = favMovieData.split(",");
                        Movie favMovie = new Movie();
                        int movieId = Integer.parseInt(movieDetails[0]);
                        favMovie.setMovieId(movieId);
                        favMovie.setTitle(movieDetails[1]);
                        favourites.add(favMovie);
                    }
                }
                user.setFavourites(favourites);

                //reading watch history
                List<UserWatchRecord> watchHistory = new ArrayList<>();
                String watchHistoryData = userData[9].replace("[", "").replace("]", "").trim();
                if (!watchHistoryData.isEmpty()) {
                    String[] watchHistoryArray = watchHistoryData.split(";");
                    for (String watchedMovieData : watchHistoryArray) {
                        String[] movieDetails = watchedMovieData.split(",");
                        int movieId = Integer.parseInt(movieDetails[0]);
                        Movie movie = new Movie();
                        movie.setMovieId(movieId);
                        movie.setTitle(movieDetails[1]);
                        LocalDate dateOfWatching = LocalDate.parse(movieDetails[2]);
                        UserRating rating = new UserRating();
                        rating.setRating(Float.parseFloat(movieDetails[3].trim()));
                        UserWatchRecord record = new UserWatchRecord(user.getID(), movie, dateOfWatching, rating);
                        watchHistory.add(record);
                    }
                }
                user.setWatchHistory(watchHistory);

                // Add the user to the list of users
                addUser(user);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // (5) Write users to the file at the end of the application or when needed
    public void writeUsersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt"))) {
            for (User user : users) {
                // Write user details
                writer.write(user.getID() + "," +
                        user.getFirstName() + "," +
                        user.getLastName() + "," +
                        user.getEmail() + "," +
                        user.getUsername() + "," +
                        user.getPassword() + "," +
                        user.getWatchedMovies() + "," +
                        user.getPlan().getSubscriptionType()); // Assuming Subscription class has getPlanType() method
                // Write user's favourite movies
                writer.write(",[");
                for (Movie favMovie : user.getFavourites()) {
                    writer.write(favMovie.getMovieId() + "," + favMovie.getTitle() + ","+ ";");
                }
                writer.write("]");

                // Write user's watch history
                writer.write(",[");
                for (UserWatchRecord watchedMovie : user.getWatchHistory()) {
                    writer.write(watchedMovie.movie.getMovieId() + "," + watchedMovie.movie.getTitle() + "," +
                            watchedMovie.dateOfWatching + "," + watchedMovie.rating.getRating() + ","+";");
                }
                writer.write("],");

                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //(6)A method to read All Movie data from the file
    public void readMoviesFromFile() {
        List<Movie> movieList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("movies.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] movieData = line.split(",", -1); // -1 allows for empty entries
                Movie movie = new Movie();
                // Set basic movie data
                movie.setMovieId(Integer.parseInt(movieData[0]));
                movie.setTitle(movieData[1]);
                movie.setReleaseDate(LocalDate.parse(movieData[2]));
                movie.setDuration(Double.parseDouble(movieData[3]));
                movie.setGenre(movieData[4]);
                movie.setLanguages(movieData[5]);
                movie.setCountry(movieData[6]);
                movie.setBudget(Double.parseDouble(movieData[7]));
                movie.setRevenue(Double.parseDouble(movieData[8]));
                movie.setRating(Double.parseDouble(movieData[9]));
                movie.setNoOfWatches(Integer.parseInt(movieData[10]));

                // Read and assign director reference
                String directorName = movieData[11];
                if (!directorName.equals("null")) {
                    Director director = moviemanager.getDirectorByName(directorName); // Method to find director
                    movie.setDirector(director);
                }
                // Read and assign cast references
                List<Cast> castList = new ArrayList<>();
                String[] castArray = movieData[12].replace("[", "").replace("]", "").split(";");
                for (String castName : castArray) {
                    if (!castName.isEmpty()) {
                        Cast cast = moviemanager.getCastByName(castName);
                        castList.add(cast);
                    }
                }
                movie.setCast(castList);
                // Read and assign ratings
                List<UserRating> ratingsList = new ArrayList<>();
                String[] ratingsArray = movieData[13].replace("[", "").replace("]", "").split(";");
                for (String ratingStr : ratingsArray) {
                    if (!ratingStr.isEmpty()) {
                        UserRating rating = new UserRating();
                        rating.setRating(Double.parseDouble(ratingStr)); // Assuming ratings are of type Double
                        ratingsList.add(rating);
                    }
                }
                movie.setRatings(ratingsList);
                // Add the movie to the list
                movieList.add(movie);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        moviemanager.set_list_of_movies(movieList);
    }
    //(7)A method to read All cast data from the file and set it in an arraylist of cast
    public void readCastFromFile() {
        List<Cast> castList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("casts.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] castData = line.split(",", -1);
                Cast cast = new Cast();
                cast.setFirstName(castData[0]);
                cast.setLastName(castData[1]);
                cast.setDateOfBirth(LocalDate.parse(castData[2]));
                cast.setGender(castData[3]);
                cast.setNationality(castData[4]);
                cast.setCastSocialMedia(castData[5]);
                // Read cast movies
                List<Movie> castMovies = new ArrayList<>();
                String[] castMoviesArray = castData[6].replace("[", "").replace("]", "").split(";");
                for (String movieData : castMoviesArray) {
                    String[] movieDetails = movieData.split(",", -1);
                    if (movieDetails.length == 2) {
                        try {
                            Movie movieObj = new Movie();
                            movieObj.setMovieId(Integer.parseInt(movieDetails[0]));  // Movie ID
                            movieObj.setTitle(movieDetails[1].trim());  // Movie Title
                            castMovies.add(movieObj);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid movie ID format: " + movieDetails[0]);
                        }
                    }
                }
                cast.setCastMovies(castMovies);
                castList.add(cast);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        moviemanager.setCasts(castList);
    }
    //(8)This method to read director data from the file
    public void readDirectorsFromFile() {
        List<Director> directorList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("directors.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] directorData = line.split(",", -1);
                Director director = new Director();

                director.set_full_name(directorData[0]);
                director.setDateOfBirth(LocalDate.parse(directorData[1]));
                director.setGender(directorData[2]);
                director.setNationality(directorData[3]);
                director.setSocialMediaLink(directorData[4]);

                // Read directed movies
                List<Movie> directedMovies = new ArrayList<>();
                String[] directedMoviesArray = directorData[5].replace("[", "").replace("]", "").split(";");
                for (String movieData : directedMoviesArray ) {
                    String[] movieDetails = movieData.split(",", -1);
                    if (movieDetails.length == 2) {
                        try {
                            Movie movieObj = new Movie();
                            movieObj.setMovieId(Integer.parseInt(movieDetails[0]));  // Movie ID
                            movieObj.setTitle(movieDetails[1].trim());  // Movie Title
                            directedMovies.add(movieObj);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid movie ID format: " + movieDetails[0]);
                        }
                    }
                }
                director.setMovies(directedMovies);

                directorList.add(director);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        moviemanager.setDirectors(directorList);
  }
}
