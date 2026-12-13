import java.util.Scanner;

// This is the MAIN class. The program starts here.
public class OrderingApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ARRAY of MenuItem. It holds Meals AND Drinks (POLYMORPHISM).
        MenuItem[] menu = new MenuItem[5];
        menu[0] = new Meal("M01", "Chicken Adobo", 65, 10);
        menu[1] = new Meal("M02", "Pork Sinigang", 70, 8);
        menu[2] = new Meal("M03", "Fried Rice", 55, 12);
        menu[3] = new Drink("D01", "Iced Tea", 25, 15);
        menu[4] = new Drink("D02", "Milk Tea", 45, 9);

        int choice = -1;

        // MENU LOOP: keeps repeating until the user types 0
        while (choice != 0) {
            System.out.println("\n[1] View menu");
            System.out.println("[2] Place order");
            System.out.println("[0] Exit");
            System.out.print("Choose: ");

            // If the user types letters, show a message instead of crashing
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
                continue;   // go back to the top of the loop
            }

            if (choice == 1) {
                // Each item prints itself. Same call, different objects.
                for (int i = 0; i < menu.length; i++) {
                    menu[i].showInfo();
                }

            } else if (choice == 2) {

                // This array remembers how many of each item the customer ordered.
                // orderQty[0] belongs to menu[0], orderQty[1] to menu[1], and so on.
                int[] orderQty = new int[menu.length];

                // ORDER LOOP: add items until the user types DONE
                String code = "";
                while (!code.equalsIgnoreCase("DONE")) {
                    System.out.print("Item code (or DONE): ");
                    code = sc.nextLine();

                    if (code.equalsIgnoreCase("DONE")) {
                        continue;   // jump to the loop check, which will stop it
                    }

                    // Look for the code in the menu array
                    int index = -1;
                    for (int i = 0; i < menu.length; i++) {
                        if (menu[i].getCode().equalsIgnoreCase(code)) {
                            index = i;
                        }
                    }

                    if (index == -1) {
                        System.out.println("That code does not exist.");
                        continue;
                    }

                    // Ask how many. Keep asking until the user types a real number.
                    int qty = 0;
                    boolean validQty = false;
                    while (!validQty) {
                        System.out.print("Quantity: ");
                        try {
                            qty = Integer.parseInt(sc.nextLine().trim());
                            validQty = true;   // it was a number, so stop asking
                        } catch (NumberFormatException e) {
                            System.out.println("Please type a number.");
                        }
                    }

                    // Count what was already added + the new amount, and compare to stock
                    int wanted = orderQty[index] + qty;
                    if (qty < 1 || wanted > menu[index].getStock()) {
                        System.out.println("Not allowed. Stock left: " + menu[index].getStock());
                    } else {
                        orderQty[index] = wanted;
                        System.out.println("Added " + qty + " x " + menu[index].getName());
                    }
                }

                // CHECKOUT: go through every item and add up the money
                double total = 0;
                double totalDiscount = 0;
                boolean orderedSomething = false;

                System.out.println("\n----- RECEIPT -----");
                for (int i = 0; i < menu.length; i++) {
                    if (orderQty[i] > 0) {
                        orderedSomething = true;

                        // Meal or Drink does its own math here
                        double lineTotal = menu[i].computePrice(orderQty[i]);
                        total = total + lineTotal;
                        System.out.println(menu[i].getName() + " x " + orderQty[i]
                                + "  PHP " + lineTotal);

                        // If this item is Discountable (a Meal), ask for its discount
                        if (menu[i] instanceof Discountable) {
                            Discountable d = (Discountable) menu[i];
                            totalDiscount = totalDiscount + d.applyDiscount(lineTotal);
                        }

                        // Update the stock
                        menu[i].reduceStock(orderQty[i]);
                    }
                }

                if (orderedSomething) {
                    System.out.println("Subtotal: PHP " + total);
                    System.out.println("Discount: PHP " + totalDiscount);
                    System.out.println("TOTAL:    PHP " + (total - totalDiscount));
                } else {
                    System.out.println("Nothing was ordered.");
                }
                System.out.println("-------------------");

            } else if (choice != 0) {
                System.out.println("Wrong number. Pick 1, 2 or 0.");
            }
        }

        System.out.println("Goodbye!");
    }
}
