package vu.lotteryusingstrings;

import java.util.Scanner;

public class LotteryUsingStrings {
    public static void main(String[] args) {
      
        int lotteryNumber = (int)(Math.random() * 90 + 10);
        String lottery = String.valueOf(lotteryNumber);

        try ( 
                Scanner input = new Scanner(System.in)) {
            System.out.print("Enter your lottery pick (two digits): ");
            String guess = input.nextLine();
            
            System.out.println("The lottery number is: " + lottery);
            
           
            if (guess.equals(lottery)) {
                System.out.println("Exact match: you win $10,000!");
            } else if (guess.charAt(0) == lottery.charAt(1)
                    && guess.charAt(1) == lottery.charAt(0)) {
                System.out.println("All digits match: you win $3,000!");
            } else if (lottery.contains(guess.substring(0,1))
                    || lottery.contains(guess.substring(1,2))) {
                System.out.println("One digit matches: you win $1,000!");
            } else {
                System.out.println("Sorry, no match.");
            }
        }
    }
}
