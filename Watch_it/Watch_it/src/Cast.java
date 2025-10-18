import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cast {
    private String FirstName;
    private String LastName;
    private LocalDate DateOfBirth;
    private String gender;
    private List<Movie> cast_movies;
    private String nationality;
    private String Cast_Social_Media;
    public Cast(){

    }
    public Cast(String firstName, String lastName,LocalDate dateOfBirth, String gender, String nationality,String socialMedia){
        this.FirstName=firstName;
        this.LastName=lastName;
        this.DateOfBirth=dateOfBirth;
        this.gender=gender;
        this.nationality=nationality;
        this.Cast_Social_Media=socialMedia;
        this.cast_movies=new ArrayList<>();
     }
    //getter and setter for firstname
    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String FirstName) {
        this.FirstName = FirstName;
    }

    //getter and setter for lastname
    public String getLastName() {
        return LastName;
    }

    public void setLastName(String LastName) {
        this.LastName = LastName;
    }

    public String getFullName() {
        return this.FirstName + " " + this.LastName;
    }

    //getter and setter for GetDateOfBirth
    public LocalDate getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        DateOfBirth = dateOfBirth;
    }

    //getter and setter for get-gender
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    //getter and setter for Cast_movies
    public List<Movie> getCastMovies() {
        return cast_movies;
    }

    public void setCastMovies(List<Movie> cast_movies) {
        this.cast_movies = cast_movies;
    }

    //getter and setter for nationality
    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    //getter and setter for social_media_links
    public String getCastSocialMedia() {
        return Cast_Social_Media;
    }

    public void setCastSocialMedia(String cast_Social_Media) {
        Cast_Social_Media = cast_Social_Media;
    }

    //this is a method to display data of a specific cast without its movies because I will call this method in movie
    public void display_cast() {
        System.out.println("First Name: " + FirstName + '\n' +
                "Second Name: " + LastName + '\n' +
                "Date Of Birth: " + DateOfBirth + '\n' +
                "Gender: " + gender + '\n' +
                "Nationality: " + nationality + '\n' +
                "Social_Media_Link: " + Cast_Social_Media);
    }

    //While this method is to display all cast informations If I want to display all its movies
    public void display_cast_with_movies() {
        this.display_cast();
        for (Movie movie : cast_movies) {
            movie.display_movie_data();
        }
    }
    //this method to add a specific movie to the list of movies of the cast
    public void addMovieToList(Movie movie){
        cast_movies.add(movie);
    }
    //this method to remove movie from list of movies of cast
    public void removeMovie(Movie movie) {
        cast_movies.remove(movie);  // Removes the specified movie from the cast member's list
  }
    public void updateCast() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Update Cast Details:");
        System.out.println("1. First Name");
        System.out.println("2. Last Name");
        System.out.println("3. Date of Birth");
        System.out.println("4. Gender");
        System.out.println("5. Nationality");
        System.out.println("6. Social Media Link");
        System.out.println("7. Exit");

        boolean updating = true;

        while (updating) {
            System.out.print("Enter the number of the field you want to update: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter new First Name: ");
                    setFirstName(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Enter new Last Name: ");
                    setLastName(scanner.nextLine());
                    break;
                case 3:
                    System.out.print("Enter new Date of Birth (YYYY-MM-DD): ");
                    setDateOfBirth(LocalDate.parse(scanner.nextLine()));
                    break;
                case 4:
                    System.out.print("Enter new Gender: ");
                    setGender(scanner.nextLine());
                    break;
                case 5:
                    System.out.print("Enter new Nationality: ");
                    setNationality(scanner.nextLine());
                    break;
                case 6:
                    System.out.print("Enter new Social Media Link: ");
                    setCastSocialMedia(scanner.nextLine());
                    break;
                case 7:
                    updating = false;
                    System.out.println("Exiting update menu.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
        System.out.println("Cast details updated successfully.");
    }

}
