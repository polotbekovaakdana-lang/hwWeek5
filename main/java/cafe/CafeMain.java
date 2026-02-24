package cafe;

public class CafeMain {
    public static void main(String[] args) {
        MenuItem coffee = new Coffee("Matcha", 256.00);
        MenuItem.PriceInfo coffeeCost = coffee.new PriceInfo();
        coffee.serve();
        coffeeCost.showPrice();

        MenuItem snack = new Snack("Sinabon", 190.00);
        MenuItem.PriceInfo snackInfo = snack.new PriceInfo();
        snack.serve();
        snackInfo.showPrice();
        double totalCost = coffee.getPrice() + snack.getPrice();
        System.out.println("Total price: " + totalCost);
    }
}
