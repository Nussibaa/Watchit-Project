import java.time.LocalDate;

public class Standard extends Subscription {
    final int stand_price = 100;
    private static int s_userCounter = 0;
    public final static int s_movieLimitNo = 10;
    private int s_dayCounter;

    //default constructor
    public Standard() {
        super("Standard");
        this.s_userCounter++;
    }

    public void setS_userCounter(int s_userCounter) {
        this.s_userCounter = s_userCounter;
    }

    public static int getS_userCounter() {
        return s_userCounter;
    }
    public  double getNewYearDiscount ()
    {
        if(LocalDate.now().equals(newyearDate)){
            System.out.println("HAPPY NEW YEAR ! ENJOY THE 15% DISCOUNT ");
            return stand_price*0.85;//15% discount
        }
        return stand_price;
}
}
