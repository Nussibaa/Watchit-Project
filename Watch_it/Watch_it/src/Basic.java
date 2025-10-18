import java.time.LocalDate;

public class Basic extends Subscription{
    final int basic_price=50;
    private static int b_userCounter = 0;
    public final static int b_movieLimitNo=5;

    //default constructor
    public Basic(){
        super("Basic");
        this.b_userCounter++;
    }


    public void setB_userCounter(int b_userCounter) {
        this.b_userCounter = b_userCounter;
    }

    public static int getB_userCounter() {
        return b_userCounter;
    }
    public  double getNewYearDiscount ()
    {
        if(LocalDate.now().equals(newyearDate)){
            System.out.println("HAPPY NEW YEAR ! ENJOY THE 10% DISCOUNT");
            return basic_price*0.90;//10% discount
        }
        return basic_price;//No discount
    }
}
