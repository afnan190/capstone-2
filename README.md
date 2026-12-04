# Side Quest Subs (DELI-cious Capstone 2)

A console app for Side Quest Subs, a NYC custom sandwich shop where every lunch is a side quest!

## What it does

- Build custom sandwiches: 4" / 8" / 12", white, wheat, rye or wrap
- Add meats and cheeses (with extra), regular toppings, sauces, sides, and toasted
- No infinite lettuce: each topping can only be added once
- Add drinks and chips
- Checkout shows every item, its price and the total
- Confirm saves a receipt to `receipts/` named by date and time (`yyyyMMdd-HHmmss.txt`)

## How to run

1. Open the project in IntelliJ
2. Run `Main.java`
3. Follow the menus by typing the number and pressing Enter




UML Mockups and Trajectory:

V1:
![Screenshot1.png](docs/Screenshot1.png)

V2:
![Screenshot2.png](docs/Screenshot2.png)



V3 [FINAL]:


![Screenshot3.png](docs/Screenshot3.png)

Project Board:
![Screenshot4.png](docs/Screenshot4.png)


Presentation:
![Pres1.png](docs/Pres1.png)


![Pres2.png](docs/Pres2.png)

![Pres3.png](docs/Pres3.png)



Interesting Code: One List, One Loop
Sandwiches, drinks and chips all implement the OrderItem interface, so Order keeps them in one list and totals them with one loop.

```java
// anything you can buy
public interface OrderItem {
// how much it costs
double getPrice();
// text for the screen
String getDescription();
}
```

```java
// add up everything
public double getTotal() {
double total = 0;

// one loop for all
for (OrderItem item : this.items) {
total += item.getPrice();
}

return total;
}
```