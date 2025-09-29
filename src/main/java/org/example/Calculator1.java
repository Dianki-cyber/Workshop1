package org.example;

import javax.security.sasl.SaslClient;
import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        //Create scanner
        Scanner scanner = new Scanner(System.in);
        //Create variables
        double loanAmount = 53.000;
        float interest = 7.625f;
        int years = 15 ;
        //Create question
        System.out.println("Enter loan amount:");
        loanAmount =scanner.nextDouble();
        //Types number
        System.out.println(" Loan amount " + loanAmount );
        //Create questions for interest
        System.out.println(" What is your interest? ");
        interest= scanner.nextFloat();//Type interest
        System.out.println(" MY interest " + interest );
        System.out.println(" How many years loan ?");
        System.out.println(" Is " + 15 );
          // We need to convert interest to decimal
        double  monthlyRate = interest/100.0/12;
        // We need to count total number of months
        int months = years * 12 ;
        //Formula
        //M = P × (i * (1 + i )^n / ( (1 + i)^n ) - 1)
        //Math.pow
        double topNumber = monthlyRate*Math.pow(1+ monthlyRate , months );
        //( (1 + i)^n ) - 1)
        double bottomNumber= Math.pow(1 + monthlyRate,months)-1;
        double monthlyPayment = loanAmount * (topNumber/bottomNumber);
        System.out.printf(" Monthly payment = $%.2f ", monthlyPayment);// Format how many decimal i want put

    }
}
