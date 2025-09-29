package org.example;

import java.util.Scanner;

public class Calculator2 {
    public static void main(String[] args) {
        //Create a scanner
        Scanner scanner = new Scanner(System.in);
        //Create questions
        System.out.println(" What amount of your deposit? ");
        double amountOfDeposit = scanner.nextDouble();
        System.out.println(" What is interest? ");
        double interest = scanner.nextDouble();
        System.out.println(" How many years deposit ?");
        double years = scanner.nextDouble();
        //FV = P × (1 + (r / 365) )^(365 × t) Formula
        //Math.pow
        // We need to convert interest to decimal
        double r = interest/100.0 ;
        //Apply formula :V = P × (1 + (r / 365) )^(365 × t)
        double FV = amountOfDeposit * Math.pow( 1 + r/365 ,365* years);
        double interestEarned = FV - amountOfDeposit;
        System.out.printf(" Future value (FV): $%.2f%n", FV);
        System.out.printf("Interest earned: %.2f%n" , interestEarned);




    }
}
