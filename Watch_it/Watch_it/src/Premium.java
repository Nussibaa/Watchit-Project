import java.time.LocalDate;

public class Premium extends Subscription{
    private static final int premium_price=300;
    private static int p_userCounter = 0;
    public final static int p_movieLimitNo=30;

    //default constructor
    public Premium(){
        super("Premium");
        this.p_userCounter++;
    }

    public void setP_userCounter(int p_userCounter) {
        this.p_userCounter = p_userCounter;
    }

    public static int  getP_userCounter() {
        return p_userCounter;
    }

    public double getNewYearDiscount ()
    {
        if(LocalDate.now().equals(newyearDate)){

            System.out.println("HAPPY NEW YEAR ! ENJOY THE 20% DISCOUNT");
            return premium_price*0.80;//20% discount
        }
        return premium_price;
    }
}