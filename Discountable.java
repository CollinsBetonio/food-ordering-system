// INTERFACE = a promise. Any class that says "implements Discountable"
// promises to have an applyDiscount method.
public interface Discountable {
    double applyDiscount(double amount);
}
