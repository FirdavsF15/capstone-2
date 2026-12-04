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
- **2. Clone the repository:** Easiest way is to click the green Code button,open with github desktop, and open using IntelliJ, open src ->main->java->com.pluralsight->Main.java
- **3. Project is now open in IntelliJ:** The receipts folder containing all future order receipts is included when you clone the repo
- **4. Running the application:** Main.java contains the `main` method to run
- **5. Starting page of POS application:** when you run the code you should see a big HOME page and the option to get right into making an order or exiting the application


```java 


```


![firstuml.png](initialuml.png)


This method is going to print all transactions in transactions.csv from the previous month.
It follows a similar format to the other display methods, however because we are looking for the previous month there is now a special edge case.
If the current date's month is January, we can't simply do date.getMonthValue()-1 because that would be 0.
The correct answer is December so we have to use if statements to check if we are at January and plan accordingly.

> At first, I was using fileReader in all display methods I had written so far to read each line from the transactions.csv and check values or print those Strings.
> Dave let me know in a meeting that having a Transaction class, an arrayList of Transaction objects and helper methods could make the code a lot simpler.
> Now to look through all transactions, I am using a for each loop to go through an arrayList of Transaction objects.



