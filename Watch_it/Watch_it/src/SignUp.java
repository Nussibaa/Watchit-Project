import java.util.Scanner;
import java.util.regex.Pattern;

public class SignUp {
    private User user;

    public static boolean passwordPatternMatches(String password, String regexPattern) {
        return Pattern.compile(regexPattern).matcher(password).find();
    }

    // should be adjusted to be the same logic of the email
//    public static boolean isValidPassword(String password) {
//        Pattern passwordRegex = Pattern.compile("^(?=.?[A-Z])(?=.?[a-z])(?=.?[0-9])(?=.?[#?!@$%^&*-]).{8,}$");
//        String p = String.valueOf(passwordRegex);
//        // System.out.println("Password is too weak. It must contain at least 8 characters, including at least one uppercase letter, one lowercase letter, one number, and one special character.");
//        return passwordPatternMatches(password, p);
//    }

    public SignUp() {
        Scanner scanner = new Scanner(System.in);
        boolean usernameIsUnique = false;

        while (!usernameIsUnique) {
            System.out.print("Enter your first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter your last name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter your email: ");
            String email = scanner.nextLine();

            System.out.print("Enter your username: ");
            String username = scanner.nextLine();
            usernameIsUnique = validateUsername(username);
            while (!usernameIsUnique) {
                System.out.println("Username is taken! please enter another username:");
                username = scanner.nextLine();
                usernameIsUnique = validateUsername(username);
            }

            System.out.print("Enter your password: ");
            String password = scanner.nextLine();
//            while (!isValidPassword(password)) {
//                System.out.println("Password is too weak. It must contain at least 8 characters, including at least one uppercase letter, one lowercase letter, one number, and one special character.");
//                password = scanner.nextLine();
//            }

            boolean validPlanChoice = false;
            while (!validPlanChoice) {
                System.out.println("Choose a plan (each subscription expires either after 30 days or when exceeding movie limit):");
                System.out.println("1. Basic (5 movies)");
                System.out.println("2. Standard (10 movies)");
                System.out.println("3. Premium (30 movies)");
                System.out.print("Enter your choice: ");
                int planChoice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (planChoice) {
                    case 1:
                        Subscription basicPlan = new Basic();
                        basicPlan.setSubscriptionType("Basic");
                        user = new User(firstName, lastName, email, username, password, basicPlan);
                        validPlanChoice = true;
                        break;
                    case 2:
                        Subscription standardPlan = new Standard();
                        standardPlan.setSubscriptionType("Standard");
                        user = new User(firstName, lastName, email, username, password, standardPlan);
                        validPlanChoice = true;
                        break;
                    case 3:
                        Subscription premiumPlan = new Premium();
                        premiumPlan.setSubscriptionType("Premium");
                        user = new User(firstName, lastName, email, username, password, premiumPlan);
                        validPlanChoice = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }

            registerUser();
        }

    }

    public static boolean validateUsername(String username) {
        if (FileHandler.getUsers() == null || FileHandler.getUsers().isEmpty()) {
            return true;
        }
        for (User existingUser : FileHandler.getUsers()) {
            if (existingUser.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists. Please try again.");
                return false;
            }
        }
        return true;
    }

    public void registerUser() {
        try {
            FileHandler.addUser(user);
            System.out.println("User registered successfully!");
        } catch (Exception e) {
            System.out.println("Error registering user: " + e.getMessage());
      }
   }
}
