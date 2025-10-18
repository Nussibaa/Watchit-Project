import java.time.LocalDate;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        MovieManager moviemanager = new MovieManager();
        Scanner scanner = new Scanner(System.in);
        FileHandler fileHandle = new FileHandler(moviemanager);
        fileHandle.read();
//        Director director = new Director ("Sherif","Arafa", LocalDate.of(1960, 12,25),"Male","Egyptian","https://www.facebook.com/sherif.3arafa/");
//        ArrayList<Cast>list_of_cast=new ArrayList<>();
//        Cast cast=new Cast("Ahmed","Helmy",LocalDate.of(1969, 11,18),"Male","Egyptian","https://www.facebook.com/AhmedHelmy/");
//        Cast cast2=new Cast("Amy","Samir",LocalDate.of(1987,3,31),"Female","Egyptian","https://www.instagram.com/amysamirghanem/");
//        Cast cast3=new Cast("Donia","Ghanem",LocalDate.of(1985,1,1),"Female","Egyptian","https://www.instagram.com/donia.samir.ghanem/?hl=en");
//        list_of_cast.add(cast);
//        list_of_cast.add(cast2);
//        list_of_cast.add(cast3);
//         Movie movie=new Movie(1,LocalDate.of(2011,11,2),"X-Large",2.25f,"Comedy","EGYPT","Arabic",30226320,"https://en.wikipedia.org/wiki/X-Large_(film)#/media/File:X-Large_poster.jpg",89525,director,list_of_cast);
//         ArrayList<Movie> list_of_movies = new ArrayList<>();
//         list_of_movies.add(movie);
//         cast.setCastMovies(list_of_movies);
//         cast3.setCastMovies(list_of_movies);
//         cast2.setCastMovies(list_of_movies);
//         director.setMovies(list_of_movies);
//        UserRating rating1=new UserRating(2,1,4);
//        UserRating rating2=new UserRating(1,1,4.5);
//        ArrayList<UserRating> ratings = new ArrayList<>();
//        ratings.add(rating1);
//        ratings.add(rating2);
//        movie.setRatings(ratings);
//        moviemanager.get_list_of_movies().add(movie);
//        moviemanager.setCasts(list_of_cast);
//        moviemanager.getDirectors().add(director);

        System.out.println("Welcome to Watch it!");

        boolean validInput = false; // Flag to track valid input
        int choice = -1;

        while (!validInput) {
            try {
                System.out.println("Please choose an option:\n" +
                        "1. Sign up\n" +
                        "2. Log in\n" +
                        "0. Exit\n" +
                        "Enter your choice: ");

                choice = scanner.nextInt();
                //scanner.nextLine(); // Clear the newline character from the buffer

                // Validate the input
                if (choice == 1 || choice == 2) {
                    validInput = true; // Exit loop if input is valid
                }
                else if (choice == 0) {
                    System.out.println("Exiting the program. Goodbye!");
                    return; // Exit the program
                } else {
                    System.out.println("Invalid choice. Please enter 1, 2, or 0 to exit.");
                }
            } catch (Exception e) {
                // Handle non-integer input
                System.out.println("Invalid input. Please enter a number (1, 2, or 0 to exit).");
                scanner.nextLine(); // Clear the invalid input from the scanner buffer
            }
        }

        switch (choice) {
            case 1:
                new SignUp();
                moviemanager.display_movies();
                break;
            case 2:
                Login login = new Login();
                if (login.isAdmin()) {
                    Admin admin = new Admin();

                    while (true) {
                        System.out.println("Admin Dashboard");
                        System.out.println("1. Manage Movies");
                        System.out.println("2. Manage Cast and Director");
                        System.out.println("3. View Performance Analytics");
                        System.out.println("4. Logout");
                        System.out.print("Enter your choice: ");

                        int adminChoice = -1;

                        adminChoice = scanner.nextInt();
                        scanner.nextLine(); // Clear the newline character

                        switch (adminChoice) {
                            case 1:
                                moviemanager.manageMovies();
                                break;
                            case 2:
                                System.out.println("Enter the Movie Name: ");
                                String name = scanner.nextLine();
                                moviemanager.manageCastAndDirector(moviemanager.searchMovieByName(name));
                                break;
                            case 3:
                                try {
                                    admin.MostSubsPlan();
                                    System.out.print("Enter the Month (1-12): ");
                                    int month = scanner.nextInt();
                                    scanner.nextLine(); // Clear the newline character
                                    if (month < 0 || month > 11) {
                                        System.out.println("Invalid month. Please enter a value between 0 and 11.");
                                        continue;
                                    }
                                    admin.calculateMonthlyProfit(month);
                                } catch (InvalidMonthException e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;
                            case 4:
                                System.out.println("Logging out. Goodbye!");
                                fileHandle.write();
                                return;
                            default:
                                System.out.println("Invalid choice. Please try again.");
                        }
                    }
                } else {
                    login.displayOptions(moviemanager,fileHandle);
                }
                break;
        }
        fileHandle.write();
    }
}
