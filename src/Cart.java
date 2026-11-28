public class Cart {
    private DiscountStrategy discountStrategy;

    Cart(DiscountStrategy discountStrategy){
        this.discountStrategy = discountStrategy;
    }

    public double total(double price){
        return discountStrategy.apply(price);
    }
}
