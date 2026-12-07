// "extends MenuItem" = Meal is a kind of MenuItem (INHERITANCE).
// "implements Discountable" = Meal keeps the promise to have applyDiscount.
public class Meal extends MenuItem implements Discountable {

    public Meal(String code, String name, double price, int stock) {
        super(code, name, price, stock);   // send the values up to MenuItem
    }

    // Meal's own version of computePrice: price x quantity
    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    // OVERRIDE: Meal prints itself its own way
    @Override
    public void showInfo() {
        System.out.print("[Meal]  ");
        super.showInfo();   // reuse the parent's printing
    }

    // 10% off if the amount is 200 or more, otherwise no discount
    @Override
    public double applyDiscount(double amount) {
        if (amount >= 200) {
            return amount * 0.10;
        }
        return 0;
    }
}
