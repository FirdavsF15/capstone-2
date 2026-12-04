# Capstone 2 - Point of sale Application

This CLI app is a point of sale (POS) application for Firdavs's Fabulous Taco Shop. This app allows the shop to have customers make orders digitally where they fully customize their taco orders and print out a receipt of all the order details. 
The customer goes through a series of screens and is prompted to input values according to what they want in their taco(s) and overall order.

Features include:

- Create new order
- Add Taco
  - Choose meat
  - Choose cheese
  - Choose Toppings/Sauce/Side
- Add Drink
- Add Chips & Salsa
- Confirm order by creating receipt
- Delete order if user changes their mind
- 

## Instructions to run code
- **1. Prerequisites:** running on JDK ms-17
- **2. Clone the repository:** Easiest way is to click the green Code button,open with github desktop, and open using IntelliJ, open src/main/java/Main.java
- **3. Project is now open in IntelliJ:** Receipts are saved to src/main/receipts/, which is included when you clone and already has an example receipt.
- **4. Running the application:** Main.java contains the `main` method to run
- **5. Starting page of POS application:** when you run the code you should see a big HOME page and the option to get right into making an order or exiting the application




![firstuml.png](initialuml.png)
![finaluml.png](finaluml.png)

I was just staring at the first uml design for the entire first day trying to get all the methods I will need for the whole project on there
but, I realized that I had a good enough base that leads me towards the right path. So, I just started coding and 
I ended up adding a lot of new methods, fields, and modifying methods I already had by adding a parameter.

I was contemplating if setting up this whole class design nad having this many classes and interfaces was really worth  it but when I
was wrapping up and had to display the details and total order cost I realized how simple the method I had in the Order class was
```java 
public double calculateTotal(){
        double total = 0;
        for(MenuItem m: items){
            total+=m.calculatePrice();
        }
        return total;
    }

```

Here is my brute force solution to the infinite lettuce problem:

```java
boolean[] toppings = {false, false, false, false, false, false, false, false, false};

...
        
switch(regToppingOption){
                case 1 -> {
                    if (!toppings[0]) {
                        this.toppings.add(new Regular(RegularTopping.LETTUCE));
                        toppings[0] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }


```





> 



