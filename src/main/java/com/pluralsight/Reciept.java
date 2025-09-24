package com.pluralsight;

public class Reciept {
    public static void main(String[] args) {
        String candyBar = "Feastibles ";
        double price = 5.23;
        int quantity = 3;
        System.out.println("You Bought " + quantity + " " + candyBar + "for " + (quantity * price));
    }
}
