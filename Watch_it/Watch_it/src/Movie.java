import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Movie{
    private int Movie_id;
    private LocalDate release_date;
    private String title;
    private double duration;
    private List<Cast>cast;
    private String genre;
    Director director;
    private String languages;
    private String country;
    private double budget;
    private String poster_url;
    private double revenue;
    private double rating=0.0;
    private int no_of_watches;
    private List<UserRating>ratings;


    public Movie(){
    }

    //(1)////////////////////////////////////////////////////////////////////////////////////////////////////////
    //constructor to initialize movie data
    //Movie movie = new Movie("Inception", LocalDate.of(2010, 7, 16)) <--- example for adding local date;
    public Movie(int movie_id, LocalDate release_date, String title, float duration, String genre, String country, String languages, double budget, String poster_url, double revenue, Director director, List<Cast> cast) {
        this.Movie_id = movie_id;
        this.release_date = release_date;
        this.title = title;
        this.duration = duration;
        this.genre = genre;
        this.country = country;
        this.languages = languages;
        this.budget = budget;
        this.poster_url = poster_url;
        this.revenue = revenue;
        this.director=director;
        no_of_watches=0;
        this.cast=new ArrayList<>();
        this.ratings=new ArrayList<>();
    }
    //(2)////////////////////////////////////////////////////////////////////////////////////////////////////////
    //an overloading constructor
    //movies.add(new Movie(movie_title,date,genre,rating,poster_url));
    public Movie (String movie_title,LocalDate Date,String genre,double rating,String poster_url){
        title=movie_title;
        release_date=Date;
        this.genre=genre;
        this.rating=rating;
        this.poster_url=poster_url;
       this. cast=new ArrayList<>();
        this.ratings=new ArrayList<>();
    }

    public Movie(String title, String genre, String languages, LocalDate release_date, double duration, String country, double budget, String poster_url, double revenue) {
        this.title = title;
        this.genre = genre;
        this.languages = languages;
        this.release_date = release_date;
        this.duration = duration;
        this.country = country;
        this.budget = budget;
        this.poster_url = poster_url;
        this.revenue = revenue;
        this.cast=new ArrayList<>();
        this.ratings=new ArrayList<>();
    }

    //(3)////////////////////////////////////////////////////////////////////////////////////////////////////////
    //All getters and setters of the movie informations
    //getter and setter for movieId
    public int getMovieId(){
        return Movie_id;
    }
    public void setMovieId(int movieId){
        this.Movie_id=movieId;
    }
    //getter and setter for the release_date
    public LocalDate getReleaseDate() {
        return release_date;
    }
    public void setReleaseDate(LocalDate release_date) {
        this.release_date = release_date;
    }
    //getter and setter for the movie_title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    //getter and setter for the movie_duration
    public double getDuration() {
        return duration;
    }
    public void setDuration(double duration) {
        this.duration = duration;
    }
    //getter and setter for the movie_genre
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    //getter and setter for the movie_language
    public String getLanguages() {
        return languages;
    }
    public void setLanguages(String languages) {
        this.languages = languages;
    }
    //getter and setter for the movie_country (filming location)
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    //getter and setter for the movie_budget
    public double getBudget() {
        return budget;
    }
    public void setBudget(double budget) {
        this.budget = budget;
    }
    //getter and setter for the poster_url(movie_poster)
    public String getPosterUrl() {
        return poster_url;
    }
    public void setPosterUrl(String poster_url) {
        this.poster_url = poster_url;
    }
    //getter and setter for the movie rating
    public double getRating() {
        return rating;
    }
    public void setRating(double rating){
        this.rating=rating;
    }
    //getter and setter for movie_revenue
    public double getRevenue() {
        return revenue;
    }
    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
    //getter and setter for cast
    public List<Cast> getCast() {
        return cast;
    }
    public void setCast(List<Cast> cast) {
        this.cast = cast;
    }
    //getter and setter for director
    public Director getDirector() {
        return director;
    }
    public void setDirector(Director director) {
        this.director = director;
    }
    //getter and setter for number of watches
    public int getNoOfWatches(){
        return no_of_watches;
    }
    public void setNoOfWatches(int number){
        this.no_of_watches=number;
    }
    public List<UserRating> getRatings() {return ratings;}
    public void setRatings(List<UserRating>rating){this.ratings=rating;}
    ///////////////////////////////////////METHODS/////////////////////////////////////////////////////////////////
    //(3)////////////////////////////////////////////////////////////////////////////////////////////////////////
    //a method to increment number of users who watched this movie (called in the user)
    public void increment_no_of_watches(){
        no_of_watches++;
    }
    //(4)//////////////////////////////////////////////////////////////////////////////////////////////////////////
    //This method is responsible to return a formated string of the duration of a movie in this format 1h 30m
    public String Format_Duration(){
        int hours = (int) duration;//to get only number of hours
        int minutes = (int) ((duration-hours)*60);// Get the remaining minutes
        return String.format("%dh %dm", hours, minutes);
    }
    //(5)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Method to format the release date
    public String getFormattedReleaseDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        return release_date.format(formatter);  // Return formatted date
    }
    //(6)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //a method to display movie Data without all actors of movie in order to call this method in displaying cast details
    //More declaration I will call this method in displaying movies of a specific actor so I need to display without actors of the movie
    public void display_movie_data(){
        String Duration=Format_Duration();
        String Date=getFormattedReleaseDate();
        System.out.printf("Title: %s%n", title);
        System.out.printf("Rating: %.1f%n", rating);
        System.out.printf("Release Date: %s%n",Date);
        System.out.printf("Duration: %s", Duration);
        System.out.printf("Genre: %s%n", genre);
        System.out.printf("Language: %s%n", languages);
        System.out.printf("Country: %s%n", country);
        System.out.printf("Poster: %s%n", poster_url);
        System.out.printf("Views: %d%n", no_of_watches);
        director.DisplayDetails();
    }
    //(7)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //this method to display movie data with all its actors
    public void display_movie_data_with_cast(){
        display_movie_data();
        for (Cast actor:cast){
            actor.display_cast();
        }
    }
    //(8)/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //calculating overall rating of the movie
    public double calculateAverageRating() {
        return ratings.stream()
                //mapToDouble is to convert stream to Double
                //maps each UserRating object to its rating value (which is a double).
                .mapToDouble(UserRating::getRating)//This method is called on each UserRating object in the stream to extract the rating.
                .average()//to calculate average value in the stream
                .orElse(0.0);//this to return zero in case if the stream is empty
    }
    //(9)////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //this to add the rating of the user to the list of ratings
    public void add_user_rating(UserRating rating){
        if (rating.getMovieId()!=this.getMovieId()){
            //this will throw an exception that id does not match
            System.out.println("Rating does not belong to this movie.");
        }
        ratings.add(rating);
        setRating(this.calculateAverageRating());//to update the rating of the movie
    }
    //(10)//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // method that has update movie fields and calls their methods
    public void updateMovieField(int choice,Scanner scanner,MovieManager moviemanager) {
        switch (choice) {
            case 1 -> updateTitle(scanner);
            case 2 -> director.updateDirector(scanner,moviemanager);//I will send movie manager to help me search by name
            case 3 -> updateDuration(scanner);
            case 4 -> updateCountry( scanner);
            case 5 -> updateGenre(scanner);
            case 6 -> updateReleaseDate(scanner);
            case 7 -> CastToUpdate();
            case 8 -> updateLanguages(scanner);
            case 9 -> updateBudget(scanner);
        }
    }

    //update budget method
    public void updateBudget(Scanner scanner) {
        System.out.print("Enter new budget: ");
        double new_budget = scanner.nextDouble();
        setBudget(new_budget);
    }
    //update language method
    public void updateLanguages(Scanner scanner) {
        System.out.print("Enter new language:");
        String new_languages = scanner.nextLine();
        setLanguages(new_languages);
    }

    //update cast method
    public void CastToUpdate() {
        List<Cast> NewCastList = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter the names of the cast members separated by a (,):");
        String NewCast = scan.nextLine();
        if (NewCast.isEmpty()) {
            System.out.println("No cast members entered.");
            return;
        }
        String[] names = NewCast.split(",");// split the input string into individual names
        for (String name : names) {

        }
        this.setCast(NewCastList);
    }
    //update release date method
    public void updateReleaseDate(Scanner scanner) {
        try {
            System.out.print("Enter new release date (YYYY-MM-DD): ");
            LocalDate new_release_date = LocalDate.parse(scanner.nextLine());//to convert from string to localdate
            setReleaseDate(new_release_date);
        } catch (DateTimeParseException e) {
            //this exception to handle if I couldn't do a conversion from string to localdate
            System.out.println("Error: please enter a valid date in  MM-DD-YYYY");
        }

    }
    //update genre method
    public void updateGenre(Scanner scanner) {
        System.out.print("Enter new genre:");
        String new_genre = scanner.nextLine();
        setGenre(new_genre);
    }
    //update country method
    public void updateCountry(Scanner scanner) {
        System.out.print("Enter new country");
        String new_country = scanner.nextLine();
        setCountry(new_country);
    }
    //update duration method
    public void updateDuration(Scanner scanner) {
        try {
            System.out.print("Enter new duration: ");
            double new_duration = Double.parseDouble(scanner.nextLine()); //Double.parseDouble this is because scanner returns a string and duration is double and this converts string to double
            setDuration(new_duration);
        } catch (NumberFormatException e) {
            System.out.println("Error:please enter a valid number for duration");
        }

    }
    //update title method
    public void updateTitle(Scanner scanner) {
        System.out.println("Enter new title:");
        String new_title = scanner.nextLine();
        setTitle(new_title);
    }
    public void addToCastList(Cast cast){
         this.cast.add(cast);
    }
}