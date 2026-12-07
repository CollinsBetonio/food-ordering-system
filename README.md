# Food Ordering System (School Canteen)

IT-OOPROG21 final project: a menu-driven Java console program.

Members: (Collins P. Betonio), (  )
Section:  (2E)

## What it does
- Menu: [1] View menu, [2] Place order, [0] Exit (repeats until Exit)
- Shows each item with its price and remaining stock
- An order can have several items and quantities
- Rejects item codes that do not exist and quantities above the stock
- Stock goes down after the order, and the receipt shows subtotal, discount and total

## Pricing rules
- Meal: price x quantity, and 10% off when the meal line is PHP 200 or more
- Drink: (price + PHP 3 cup fee) x quantity, no discount

## Classes
- `MenuItem` (abstract): code, name, price, stock, abstract `computePrice(int qty)`
- `Meal` extends MenuItem and implements `Discountable`
- `Drink` extends MenuItem
- `Discountable` (interface): `applyDiscount(double amount)`
- `OrderingApp`: main class with the menu loop and order workflow

## How to run
```
javac *.java
java OrderingApp
```

## Contributions
- (Collins P. Betonio): MenuItem, Meal, Drink, menu display
- (  ): Discountable, order loop, stock update, receipt

## Acknowledgement
This project was developed with help from an AI assistant (Claude). We reviewed, tested and understand all of the code.
