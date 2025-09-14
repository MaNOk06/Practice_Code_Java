/*
CafeCalculator.java
Martha Naa Okailey Afful
11 September 2025
To calculate the total cost of items purchased
*/

public class CafeCalculator {
    public static void main(String[] args){

        int Sandwiches = 2;
        int Drinks = 3;

        double sandwich_price = 15.50;
        double drinks_price = 7.25;

        double tax_rate = 0.05;

        double total_before_tax =(Sandwiches * sandwich_price) + (Drinks * drinks_price);
        double tax_amount = total_before_tax * tax_rate;

        double final_bill = total_before_tax + tax_amount;

        double amount_paid = 60.00;
        double change = amount_paid - final_bill;

        // Type casting to convert the change which is a double to an integer which is a whole number.
        // int cedis to get the whole number part of the change.
        int cedis = (int) change;

        // Math is a class hence "M" and .round is a method of the math class. * 100 to convert pesewas from cedis.
        int pesewas = (int) (Math.round(change - cedis) * 100);

        System.out.println("Number of sandwiches ordered " + Sandwiches);
        System.out.println("Number of drinks ordered " + Drinks);
        System.out.println("Subtotal is GHS " + total_before_tax);
        System.out.println("Tax on items is GHS " + tax_amount);
        System.out.println("Total is GHC " + final_bill);
        System.out.println("Your change is " + cedis + " cedis and " + pesewas + " pesewas");
    }
}