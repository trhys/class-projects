/**
 * CS 109 Nested Loops Assignment
 * This program takes a user input and calculates the perfect 
 * numbers (ex: 1 - 200) in order to demonstrate
 * the use of nested loops.
 * 
 * Runs on the command line and if an integer argument is provided
 * will run automatically at that figure, otherwise it will prompt
 * 
 * For just the basic assignment requirement (print perfect
 * numbers up to 200), run with the argument 200.
 * 
 * After 4 zeroes execution time gets pretty bad (e.g., 10000 and above)
 * and int will overflow past 2147483647 (Integer.MAX_VALUE)
 * and thus will trigger an exception if the input is not a valid integer.
 * (e.g., 'abc', '123abc', '12.3', '2147483648')
 */

import java.util.Scanner;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        try {
            int highest = getHighestFromUser();
            ArrayList<Integer> perfectNums = PerfectNumberCalculator.getPerfectNums(highest);
            System.out.println("Perfect numbers up to " + highest + ": " + perfectNums);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static int getHighestFromUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the highest number to check for perfect numbers: ");
        
        // check input is a valid integer
        if (!scanner.hasNextInt()) {
            throw new IllegalArgumentException("Input must be an integer > 0 and <= " + Integer.MAX_VALUE);
        }

        // get the highest number from the input
        int highest = scanner.nextInt();

        // validate highest is greater than 0
        if (highest <= 0) {
            throw new IllegalArgumentException("Input must be an integer > 0 and <= " + Integer.MAX_VALUE);
        }

        return highest;
    }
}

class PerfectNumberCalculator {
    // takes an int (highest) and returns 
    // an array of perfect numbers up to that number
    public static ArrayList<Integer> getPerfectNums(int highest) {
        ArrayList<Integer> perfectNums = new ArrayList<>(); // array to be returned

        for (int i = 1; i <= highest; i++) { // iterates up to highest
            int sum = 0; // sum of divisors of i
            for (int j = 1; j < i; j++) { // iterate potential divisors of i
                if (i % j == 0) { // take modulo of i by j to check if j is a divisor
                    sum += j; // add divisor to sum
                } else {
                    continue; // this number is not a divisor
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
