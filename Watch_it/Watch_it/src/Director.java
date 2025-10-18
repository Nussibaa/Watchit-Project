import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Director {
    private String firstname;
    private String lastname;
    private String fullName;
    private LocalDate dateOfBirth;
    private String gender;
    private String nationality;
    private List<Movie> movies;
    private String socialMediaLink;

    public Director(String firstname, String lastname, LocalDate dateOfBirth, String gender, String nationality,String socialMediaLink){
        this.firstname = firstname;
        this.lastname = lastname;
        fullName = firstname + " " + lastname;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.nationality = nationality;
        this.socialMediaLink = socialMediaLink;
        this.movies = new ArrayList<>();
    }

    public Director(){

    }

    public void setFirstname(String firstname){
        this.firstname=firstname;
    }
    public String getFirstname(){
        return firstname;
    }

    public void setLastname(String lastname){
        this. lastname=lastname;
    }
    public String getLastname() {
        return lastname;
    }

    public String get_full_name(){
        return fullName;
    }
    public void set_full_name(String name){
        this.fullName=name;
    }

    public void setDateOfBirth(LocalDate dateOfBirth){
        this.dateOfBirth=dateOfBirth;
    }
    public LocalDate getDateOfBirth(){
        return  dateOfBirth;
    }

    public  void  setGender( String gender) {
        this. gender = gender;
    }
    public String getGender (){
        return gender;
    }

    public void setNationality(String nationality) {
        this. nationality = nationality;
    }
    public String getNationality() {
        return nationality;
    }

    public void setMovies(List<Movie>movies) {
        this.movies = movies;
    }
    public List<Movie> getMovies() {
        return movies;
    }

    public String getSocialMediaLink() {
        return socialMediaLink;
    }
    public void setSocialMediaLink(String socialMediaLink) {
        this.socialMediaLink = socialMediaLink;
    }

    //This method is to add a new movie to the list of movies of the director
    public void addMovieToList(Movie movie){
        this.movies.add(movie);
    }
    //This method is to remove movie from the list of movies of the director
    public void removeMovie(Movie movie) {
        movies.remove(movie);  // Removes the specified movie from the director's list
    }
    public void DisplayDetails(){
        System.out.println("director details");
        System.out.println("director name: " + getFirstname() + " " + getLastname());
        System.out.println("date of birth: " + getDateOfBirth());
        System.out.println("gender: " + getGender());
        System.out.println("nationality: " + getNationality());
        System.out.println("social media link: " + getSocialMediaLink());
        System.out.println("movies list:" + getMovies());
    }

    //this method to enable the director edit his data (add a new movie to the list of movies/delete a movie from the list)
    public void updateMoviesList(Scanner scanner,MovieManager moviemanager) {
        System.out.println("1. Add a new movie");
        System.out.println("2. Remove a movie");
        System.out.print("Enter your choice: ");
        int choice = MovieManager.getValidNumberInput(scanner, "Enter your choice (1-2): ", 1, 2);
        switch (choice) {
            case 1 -> {
                System.out.print("Enter the title of the movie to add: ");
                String movieTitle = scanner.nextLine();
                Movie movie=moviemanager.searchMovieByName(movieTitle);
                if (movie != null) {
                    // Add movie to the director's movie list if it exists
                    this.movies.add(movie);
                    System.out.println("Movie added to director's list!");
                } else {
                    System.out.println("Movie not found.");
                }
            }
            case 2 -> {
                System.out.print("Enter the title of the movie to remove: ");
                String movieTitle = scanner.nextLine();
                Movie movie=moviemanager.searchMovieByName(movieTitle);
                if (movie!=null&&this.movies.contains(movie)){
                    movies.remove(movie);
                    System.out.println("Movie removed from director's list.");
                }
                else{
                    System.out.println("Movie not found in the director's list.");
                }
            }
            default -> System.out.println("Invalid choice.");
        }
    }
    public void updateDirector(Scanner scanner,MovieManager moviemanager) {
        boolean continueUpdating = true;

        while (continueUpdating) {
            System.out.println("\nWhat would you like to update in the director?");
            System.out.println("1. First Name");
            System.out.println("2. Last Name");
            System.out.println("3. Date of Birth");
            System.out.println("4. Gender");
            System.out.println("5. Nationality");
            System.out.println("6. Movies");
            System.out.println("7. Social Media Links");
            System.out.println("8. Exit");

            int choice = MovieManager.getValidNumberInput(scanner, "Enter your choice (1-8): ", 1, 8);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter new first name: ");
                    String firstName = scanner.nextLine();
                    setFirstname(firstName);
                }
                case 2 -> {
                    System.out.print("Enter new last name: ");
                    String lastName = scanner.nextLine();
                    setLastname(lastName);
                }
                case 3 -> {
                    try {
                        System.out.print("Enter new date of birth: ");
                        LocalDate dob = LocalDate.parse(scanner.nextLine());
                        setDateOfBirth(dob);
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Please try again.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter new gender: ");
                    String gender = scanner.nextLine();
                    setGender(gender);
                }
                case 5 -> {
                    System.out.print("Enter new nationality: ");
                    String nationality = scanner.nextLine();
                    setNationality(nationality);
                }
                case 6 ->
                        updateMoviesList(scanner,moviemanager);
                case 7 -> {
                    System.out.print("Enter updated social media link:");
                    String link = scanner.nextLine();
                    setSocialMediaLink(link);
                }
                case 8 -> {
                    continueUpdating = false;
                    System.out.println("Exiting director update menu.");
                }
            }
      }
   }
}
