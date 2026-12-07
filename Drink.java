// Drink is also a kind of MenuItem, but it does NOT have a discount.
public class Drink extends MenuItem {

    public Drink(String code, String name, double price, int stock) {
        super(code, name, price, stock);
    }

    // Drink's own version of computePrice: (price + 3 cup fee) x quantity
    @Override
    public double computePrice(int qty) {
        return (getPrice() + 3) * qty;
    }

    // OVERRIDE: Drink prints itself its own way
    @Override
    public void showInfo() {
        System.out.print("[Drink] ");
        super.showInfo();
        System.out.println("        (+PHP 3 cup fee per drink)");
    }
}
