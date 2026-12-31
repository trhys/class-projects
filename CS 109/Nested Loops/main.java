/**
 * CS 109 Nested Loops Assignment
 * This program takes a user input and calculates the perfect 
 * numbers (ex: 1 - 200) in order to demonstrate
 * the use of nested loops.
 * 
 * When run with 'java main', it will prompt the user for input,
 * and then display the perfect numbers up to the entered value.
 * 
 * After 4 zeroes execution time gets pretty bad (e.g., 10000 and above)
 * will trigger an exception if the input is not a valid number.
 * (e.g., 'abc', '123abc', '12.3', '9223372036854775808')
 */

import java.util.Scanner;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        // runs in a try-catch block to handle invalid input
        try {
            // gets the user input and puts it into the variable 'highest'
            long highest = getHighestFromUser();

            // passes highest to the getPerfectNums method to calculate perfect numbers
            ArrayList<Long> perfectNums = getPerfectNums(highest);

            // prints the result to the terminal
            System.out.println("Perfect numbers up to " + highest + ": " + perfectNums);
        } catch (IllegalArgumentException e) {
            // prints the error message if input is invalid
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static long getHighestFromUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the highest number to check for perfect numbers: ");
        
        // check input is a valid number
        if (!scanner.hasNextLong()) {
            throw new IllegalArgumentException("Input must be a whole number > 0 and <= " + Long.MAX_VALUE);
        }

        // get the highest number from the input
        long highest = scanner.nextLong();

        // validate highest is greater than 0
        if (highest <= 0) {
            throw new IllegalArgumentException("Input must be a whole number > 0 and <= " + Long.MAX_VALUE);
        }

        return highest;
    }

    /* iterates through all numbers from 1 to highest
       and returns an ArrayList of perfect numbers 

       a number is a perfect number if the sum of its divisors
       equal itself.
       */
    public static ArrayList<Long> getPerfectNums(long highest) {
        ArrayList<Long> perfectNums = new ArrayList<>(); // array to be returned

        // iterate through all numbers from 1 to highest
        for (long i = 1; i <= highest; i++) {
            
            // track the sum of all divisors of i
            long sum = 0;

            // loop through all numbers less than i to find divisors
            for (long j = 1; j < i; j++) {

                // take modulo of i by j to check if j is a divisor
                // and add it to the sum if it is
                if (i % j == 0) { 
                    sum += j;
                }
            }

            // check if sum of divisors equals the number itself
            if (sum == i) {
                perfectNums.add(i); // add perfect number to array
            }
        }

        return perfectNums; // return array of perfect numbers
    }
}

