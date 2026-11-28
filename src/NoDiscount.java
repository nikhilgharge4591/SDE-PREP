
interface DiscountStrategy{
    double apply(double price);
}

public class NoDiscount implements DiscountStrategy {

    @Override
    public double apply(double price) {
        return 0;
    }
}


