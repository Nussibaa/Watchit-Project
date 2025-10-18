import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.ArrayList;
//import my_classes.Basic;
//import my_classes.Standard;
//import my_classes.Premium;
import java.util.Scanner;

public class Admin {
    private final String username = "Admin@11";
    private final String password = "1234";
    protected LocalDate endOfMonth = LocalDate.now();
    private int totalProfit;
    // This line initializes an ArrayList named month with 12 elements, all set to the value 0 "as an initial value and not to be null"
    public static ArrayList<Integer> month = new ArrayList<>(Collections.nCopies(12, 0));
    // Constructor Injection
    public Admin() {

    }

    // getter for Username
    public String getUsername() {
        return username;
    }

    // getter for password
    public String getPassword() {
        return password;
    }

    public LocalDate getEndOfMonth() {
        return endOfMonth;
    }

    public void setEndOfMonth(LocalDate endOfMonth) {
        this.endOfMonth = endOfMonth;
    }

    public int getTotalProfit() {
        return totalProfit;
    }

    public void setTotalProfit(int totalProfit) {
        this.totalProfit = totalProfit;
    }

    public void MostSubsPlan() {
        // Math.max is a static method from the Math class in Java that returns the larger of two given numbers.
    //    if (endOfMonth.getDayOfMonth() == 30) {
            int maxCount = Math.max(Basic.getB_userCounter(), Math.max(Standard.getS_userCounter(), Premium.getP_userCounter()));

            if (maxCount == Basic.getB_userCounter()) {
                System.out.println("The Most Subscribed plan is : Basic");
            } else if (maxCount == Standard.getS_userCounter()) {
                System.out.println("The Most Subscribed plan is : Standard");
            } else {
                System.out.println("The Most Subscribed plan is : Premium");
    //        }
        }
    }

    public void calculateMonthlyProfit(int month) throws InvalidMonthException {
        // checks the month number
        if (month < 0 || month >= this.month.size()) {
            throw new InvalidMonthException("Invalid Month!!");
        }

        //if (endOfMonth.getDayOfMonth() == 30)//If today is the 30th day, the method will proceed to calculate the monthly profit.
        //{
            // Calculate total profit for the month
            totalProfit = calculateBasicProfit() + calculateStandardProfit() + calculatePremiumProfit();

            // Add total profit to month ArrayList
            this.month.set(month, totalProfit);

            System.out.println(totalProfit);

            // Reset total profit for next month
            totalProfit = 0;
        //}
    }

    private int calculateBasicProfit() {
        // Replace with actual calculation based on basic user count
        int b_userCounter = Basic.getB_userCounter() /* Your logic to get basic user count */;
        return b_userCounter * 50;
    }

    private int calculateStandardProfit() {
        // Replace with actual calculation based on standard user count
        int s_userCounter = Standard.getS_userCounter();
        return s_userCounter * 100;
    }

    private int calculatePremiumProfit() {
        // Replace with actual calculation based on premium user count
        int p_userCounter = Premium.getP_userCounter(); // getter eli 3and mariam ;/* Your logic to get premium user count */;
        return p_userCounter * 300;
    }

    // Removed MostSubsPlan method (unchanged logic can be implemented elsewhere)

    public void TopMonthRevenue() {
        int month = this.month.stream()
                .mapToInt(Integer::intValue)//.mapToInt(Integer::intValue) converts these Integer objects into primitive int values
                .max() // It's necessary '.mapToInt()' because the .max() method works with primitive int values, not the wrapper Integer type.
                .orElseThrow(() -> new IllegalStateException("No profits available"));
        int maxProfitIndex = this.month.indexOf(month); // Once the maximum profit (month) is found, its index is determined using .indexOf().
        System.out.println("Total Profit for Month Number " + maxProfitIndex + ": " + month);
    }

//    public void DisplayDashboard() {
//        System.out.println("What would you like to do Today? \n");
//
//        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
//            while (true) {
//                // Displaying Admin Menu
//                System.out.println("Admin Dashboard");
//                System.out.println("1. Manage Movies");
//                System.out.println("2. Manage Cast and Director");
//                System.out.println("3. View Performance Analytics");
//                System.out.println("4. Logout");
//                System.out.print("Enter your choice: ");
//
//                String input = reader.readLine();
//                int choice;
//
//                try {
//                    choice = Integer.parseInt(input); // Convert input to an integer
//                } catch (NumberFormatException e) {
//                    System.out.println("Invalid input. Please enter a valid number.");
//                    continue; // Restart the loop
//                }
//
//                switch (choice) {
//                    case 1:
//                        if (movieManager == null) {
//                            System.out.println("MovieManager is not initialized.");
//                            break;
//                        }
//                        movieManager.manageMovies();
//                        break;
//                    case 2:
//                        if (movieManager == null) {
//                            System.out.println("MovieManager is not initialized.");
//                            break;
//                        }
//                        System.out.println("Enter the Movie Name: ");
//                        String name = reader.readLine(); // Read movie name
//                        movieManager.manageCastAndDirector(movieManager.searchMovieByName(name));
//                        break;
//                    case 3:
//                        try {
//                            MostSubsPlan();
//                            System.out.println("Enter the Month (0-11): ");
//                            String monthInput = reader.readLine();
//                            int month;
//
//                            try {
//                                month = Integer.parseInt(monthInput); // Convert to integer
//                                if (month < 0 || month > 11) {
//                                    System.out.println("Invalid month. Please enter a value between 0 and 11.");
//                                    continue;
//                                }
//                            } catch (NumberFormatException e) {
//                                System.out.println("Invalid input. Please enter a valid number.");
//                                continue;
//                            }
//
//                            calculateMonthlyProfit(month);
//                        } catch (InvalidMonthException e) {
//                            System.out.println("Error: " + e.getMessage());
//                        }
//                        break;
//                    case 4:
//                        System.out.println("Logging out. Goodbye!");
//                        return; // Exit the loop
//                    default:
//                        System.out.println("Invalid choice. Please try again.");
//                }
//            }
//        } catch (Exception e) {
//            System.out.println("An unexpected error occurred: " + e.getMessage());
//        }
//    }

}
