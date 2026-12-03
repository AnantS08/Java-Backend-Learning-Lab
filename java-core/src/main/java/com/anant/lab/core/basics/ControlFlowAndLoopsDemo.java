package com.anant.lab.core.basics;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControlFlowAndLoopsDemo {

    public static void main(String[] args) {
        // 1. Guard Clauses (Early return keeps if/else flat and readable)
        System.out.println("Access check: " + checkAccess(true, false));

        // 2. Classic Switch Statement (Requires 'break' to prevent fall-through to the next case)
        int code = 2;
        switch (code) {
            case 1:
                System.out.println("Classic switch: Status OK");
                break; // Exits switch block; without this, case 2 would also run
            case 2:
                System.out.println("Classic switch: Status Warning");
                break;
            default:
                System.out.println("Classic switch: Unknown Status");
        }

        // 3. Modern Switch Expression (Java 14+): Returns a value, no 'break' or fall-through bugs
        String day = "SATURDAY";
        String dayType = switch (day) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Weekday";
            case "SATURDAY", "SUNDAY" -> "Weekend";
            default -> "Unknown day";
        };
        System.out.println(day + " is a " + dayType);

        // 4. Loops: for, while, do-while, and enhanced for
        System.out.print("for loop: ");
        for (int i = 1; i <= 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        int countdown = 3;
        System.out.print("while loop: ");
        while (countdown > 0) {
            System.out.print(countdown-- + " ");
        }
        System.out.println();

        // Enhanced for-loop desugars to an Iterator on Collections.
        // Modifying the list directly inside an enhanced for-loop throws ConcurrentModificationException.
        List<String> topics = new ArrayList<>(List.of("JVM", "Operators", "Control Flow"));
        System.out.print("Enhanced for: ");
        for (String topic : topics) {
            System.out.print("[" + topic + "] ");
        }
        System.out.println();

        // 5. Jump Statements: continue, break, and labeled break
        // 'continue' skips the current iteration and moves to the next one
        System.out.print("continue (odd numbers 1-6): ");
        for (int i = 1; i <= 6; i++) {
            if (i % 2 == 0) {
                continue; // Skips printing even numbers
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // 'break' terminates the loop immediately
        System.out.print("break (stop at 4): ");
        for (int i = 1; i <= 6; i++) {
            if (i == 4) {
                break; // Exits the loop completely when i reaches 4
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // Labeled 'break' exits an outer loop from inside a nested inner loop
        System.out.println("Labeled break (nested grid search):");
        outerLoop:
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (row == 2 && col == 2) {
                    System.out.println("  Target found at (" + row + "," + col + ") -> breaking outerLoop");
                    break outerLoop; // Exits both inner and outer loops immediately
                }
                System.out.println("  Checking (" + row + "," + col + ")");
            }
        }

        // 6. Recursion (Allocates a new Stack Frame per call; deep recursion risks StackOverflowError)
        int n = 5;
        System.out.println("Factorial of " + n + " (recursive): " + factorial(n));

        // 7. Exceptions Primer: try / catch / finally
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter a number to divide 100 by (try 0 to trigger catch): ");
        try {
            int divisor = scanner.nextInt();
            int result = 100 / divisor; // Throws ArithmeticException (unchecked) if divisor is 0
            System.out.println("100 / " + divisor + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught unchecked exception: " + e.getMessage());
        } finally {
            // Always executes whether an exception occurred or not
            System.out.println("finally block executed: Cleaning up resources.");
            scanner.close();
        }
    }

    private static String checkAccess(boolean isLoggedIn, boolean isBanned) {
        if (!isLoggedIn) {
            return "Denied: Please log in first.";
        }
        if (isBanned) {
            return "Denied: Account is suspended.";
        }
        return "Granted: Welcome to the lab.";
    }

    private static long factorial(int n) {
        if (n <= 1) {
            return 1; // Base case stops further stack frame allocation
        }
        return n * factorial(n - 1);
    }
}