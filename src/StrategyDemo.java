public class StrategyDemo {
    public static void main(String[] args) {
        Cart cart = new Cart(new FestivalDiscount());
        double res = cart.total(2.0);
        System.out.println(res);
    }
}
