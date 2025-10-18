import java.util.Scanner;

public class Login {
    private String username;
    private String password;
    private User authenticatedUser; // To store the authenticated user if login is successful
    private boolean isAdmin;

    public Login() {
        // Start the login process
        isAdmin = login();
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public boolean login() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Your Username:");
        this.username = scanner.nextLine();

        System.out.println("Enter Your Password:");
        this.password = scanner.nextLine();
        boolean isAdmin = false;
        if (username.equals("Admin@11") && password.equals("1234")) {
            isAdmin = true;
        } else if (authenticateUser()) {
            System.out.println("Login successful! Welcome, " + authenticatedUser.getFirstName() + " " + authenticatedUser.getLastName());
        } else {
            System.out.println("Invalid username or password. Please try again.");
        }
        //scanner.close(); // Close the Scanner to avoid resource leak
        return isAdmin;
    }


    public boolean authenticateUser() {
        for (User storedUser : FileHandler.getUsers()) {
            // Secure comparison (for now, plain-text comparison; improve by hashing passwords)
            if (storedUser.getUsername().equals(username) &&
                    storedUser.getPassword().equals(password)) {
                authenticatedUser = storedUser; // Save the authenticated user
                return true;
            }
        }
        return false;
    }

    public User getAuthenticatedUser() {
        return authenticatedUser; // Allow retrieval of the authenticated user
    }


    public void displayOptions(MovieManager movieManager,FileHandler filehandler) {
        User user = getAuthenticatedUser();
        Scanner scanner = new Scanner(System.in);
     //   user.displayRecommendations(movieManager.get_list_of_movies());
        System.out.println("\nWelcome, " + user.getFirstName() + "!");
        while (true) {
            System.out.println("Please choose an option:");
            System.out.println("1. Watch Movie");
            System.out.println("2. Access Favorite Movies");
            System.out.println("3. View Watch History");
            System.out.println("4. View top rated movies");
            System.out.println("5. View top watched movies");
            System.out.println("6. Log Out");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("Enter movie name");
                    String name = scanner.nextLine();
                    Movie movie = movieManager.searchMovieByName(name);
                    if (movie == null){
                        System.out.println("Movie not found!");
                        continue;
                    }

                    boolean flag = user.hasWatchedMovie(movie);
                    if (flag == false) {
                        user.addToHistory(movie);
                    }
                    break;
                case 2:
                    user.displayFavourites();
                    break;
                case 3:
                    user.displayWatchHistory();
                    break;
                case 4:
                    movieManager.display_top_rated();
                    break;
                case 5:
                    movieManager.DisplayTopWatched();
                case 6:
                    System.out.println("Logging out...");
                    filehandler.write();
                    return; // Exit the loop and log out
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }

        }
    }
}
