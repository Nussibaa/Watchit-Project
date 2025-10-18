import java.time.LocalDate;
import java.util.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

abstract public class Subscription {


    // method getId cannot be called by class name
    private int watchedMovies;
    private User user;
    public LocalDate startDate; //need to updated so it can't be final ; ;
    public  LocalDate endDate;
    public LocalDate currentDate =LocalDate.now();
    private boolean is_active = false;
    private String SubscriptionType;
    private String newSubscriptionType;
    protected final static LocalDate  newyearDate=LocalDate.of(LocalDate.now().getYear(),1,1);//fixed New Year date

    Payment payment;


    // constructor
    public Subscription(String SubscriptionType)
    {
        this.startDate=LocalDate.now();
        this.currentDate =LocalDate.now();
        this.endDate=startDate.plusDays(30);
        this.is_active=true;
        this.SubscriptionType=SubscriptionType;
        this.watchedMovies=0;
    }
     public Subscription(){

     }
    //GETTERS AND SETTERS
    public String getSubscriptionType() {
        return SubscriptionType;
    }

    public void setSubscriptionType(String subscriptionType) {
        SubscriptionType = subscriptionType;
    }

    public String getNewSubscriptionType() {
        return newSubscriptionType;
    }

    public void setNewSubscriptionType(String newSubscriptionType) {
        this.newSubscriptionType = newSubscriptionType;
    }
    public boolean getIs_active() {
        return is_active;
    }

    public void setIs_active(boolean is_active) {
        this.is_active = is_active;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    public void setWatchedMovies(int watchCount){this.watchedMovies=watchCount;}
    public int getWatchedMovies(){return watchedMovies;}
//------------------------------------------------------------------->(methods)

    //1) check dayLimit
    public void dayLimit(LocalDate startDate)
    {

        if(currentDate.isAfter(endDate)){
            System.out.println("Your subscription has expired on :"+ endDate+".");
            System.out.println("Please repay to continue using the program.");
            is_active=false;
            Scanner scanner=new Scanner(System.in);
            System.out.println("Would you like to renew your subscription? (y/n): ");
            String userInput= scanner.nextLine().toLowerCase();
            if(userInput.equals("y"))
            {
                renewSubscription();
            }
            else {
                handleNonRenewal();
            }
        }
    }
    //2) handle if the user does not renew
    public void handleNonRenewal() {
        if (!is_active) {
            System.out.println("You chose not to renew your subscription.");
            System.out.println("Your subscription has expired, and you will no longer have access to the application");
            Scanner scanner = new Scanner(System.in);
            String userInput;
            System.out.println("Would you like to exit or try to renew again? (exit/renew): ");
            do{
                userInput = scanner.nextLine().toLowerCase();
                System.out.println("Invalid input! Please enter 'renew' or 'exit'.");
            } while(!(userInput.equals("renew")) && !(userInput.equals("exit")));
            if (userInput.equals("renew")) {
                renewSubscription();
            }
            else if(userInput.equals("exit"))
            {
                System.out.println("Thank you for using our application.Goodbye!");
                System.exit(0);
            }
        }
    }

    //3) RENEW SUBSCRIPTION
    public void renewSubscription()
    {
        System.out.println("Choose one of the following: ");
        System.out.println("1. Basic (5 movies) - 50 LE ");
        System.out.println("2. Standard (10 movies) - 100 LE");
        System.out.println("3. Premium (30 movies) - 300 LE");
        System.out.println("note that: (each subscription expires either after 30 days or when exceeding movie limit).");
        System.out.print("Enter your choice (1, 2 or 3): ");
        Scanner scanner= new Scanner(System.in);
        int answer = scanner.nextInt();
        while (answer != 1 && answer != 2 && answer != 3 ){
            System.out.println("Invalid choice! Choose a number from the list (1/2/3): ");
            answer = scanner.nextInt();
        }

        char choice;
        System.out.println("Do you wish to proceed payment? (y/n): ");
        do {
            choice = scanner.next().charAt(0);
            System.out.println("Invalid input! Enter 'y' or 'n': ");
        } while(choice != 'y' && choice != 'n');

        if (choice == 'y'){
            //proceeding payment
            payment.processPayment();

            System.out.println("Renewing subscription.....");
            LocalDate renewedStartDate=LocalDate.now();
            this.endDate=renewedStartDate.plusDays(30);
            //setting activation flag to true
            is_active=true;

            switch (answer){
                case 1:
                    user.setPlan(new Basic());
                    break;
                case 2:
                    user.setPlan(new Standard());
                    break;
                case 3:
                    user.setPlan(new Premium());
                    break;
            }

            //displaying renewal data
            System.out.println("Your subscription has been successfully renewed!");
            System.out.println("New Start date :"+startDate+" , "+ "New end date: "+endDate);
            System.out.println("Hope you enjoy.");
        } else {
            is_active = false;
            handleNonRenewal();
        }

    }
    //Abstract method define New Year Discount 
    public abstract double getNewYearDiscount ();

}
