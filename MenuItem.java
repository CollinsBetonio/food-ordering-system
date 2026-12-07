// ABSTRACT CLASS = a half-finished parent class.
// You cannot do "new MenuItem(...)". You can only make Meal or Drink.
public abstract class MenuItem {

    // PRIVATE = nobody outside this class can touch these directly (encapsulation)
    private String code;
    private String name;
    private double price;
    private int stock;

    // CONSTRUCTOR = runs when you do "new". It fills in the values.
    public MenuItem(String code, String name, double price, int stock) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // GETTERS = the allowed way to read the private values
    public String getCode()  { return code; }
    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getStock()    { return stock; }

    // The allowed way to change stock: take away what was bought
    public void reduceStock(int qty) {
        stock = stock - qty;
    }

    // ABSTRACT METHOD = no body here. Meal and Drink MUST write their own version.
    public abstract double computePrice(int qty);

    // Print one line of the menu
    public void showInfo() {
        System.out.println(code + "  " + name + "  PHP " + price + "  stock: " + stock);
    }
}
