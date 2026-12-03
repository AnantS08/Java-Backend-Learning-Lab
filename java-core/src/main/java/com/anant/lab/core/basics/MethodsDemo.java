package com.anant.lab.core.basics;

import java.util.Arrays;
import java.util.Scanner;

public class MethodsDemo {

    public static void main(String[] args) {
        // 1. Pass-by-Value with Primitives
        int originalNumber = 10;
        tryToModifyPrimitive(originalNumber);
        System.out.println("After primitive method call: " + originalNumber); // Still 10

        // 2. Pass-by-Value with Object References (Arrays)
        int[] originalArray = {10, 20, 30};
        mutateArrayElement(originalArray);
        System.out.println("After mutating element via copied reference: " + Arrays.toString(originalArray)); // [99, 20, 30]

        reassignArrayReference(originalArray);
        System.out.println("After reassigning parameter reference:     " + Arrays.toString(originalArray)); // Still [99, 20, 30]

        // 3. Method Overloading & Compiler Resolution Order
        System.out.println("Overload (int, int):       " + calculateArea(5, 4));
        System.out.println("Overload (double):         " + calculateArea(3.0));
        // Passing 'int' when only 'long' and 'Integer' exist -> compiler prefers widening (long) over boxing
        resolvePriority(42);

        // 4. Varargs (Compiled down to an array: int[])
        System.out.println("Varargs (0 args):  " + sumAll());
        System.out.println("Varargs (3 args):  " + sumAll(10, 20, 30));
        System.out.println("Varargs (array):   " + sumAll(new int[]{5, 15}));

        // 5. Recursion (Each call pushes a new frame onto the JVM Call Stack)
        System.out.println("Recursive Fibonacci(7): " + fibonacci(7));

        // 6. Interactive Sandbox via Scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter base number for recursive power calculation: ");
        int base = scanner.nextInt();
        System.out.print("Enter non-negative exponent: ");
        int exp = scanner.nextInt();

        if (exp >= 0) {
            System.out.println(base + "^" + exp + " = " + power(base, exp));
        } else {
            System.out.println("Exponent must be 0 or positive.");
        }

        scanner.close();
    }

    // --- Pass-by-Value Helpers ---
    private static void tryToModifyPrimitive(int x) {
        x = 999; // Modifies only the local copy on this method's stack frame
    }

    private static void mutateArrayElement(int[] arr) {
        arr[0] = 99; // Follows the copied memory address to the heap array and mutates index 0
    }

    private static void reassignArrayReference(int[] arr) {
        arr = new int[]{7, 8, 9}; // Pointing local copy to a new heap array does NOT affect caller's variable
    }

    // --- Method Overloading Helpers ---
    private static int calculateArea(int length, int width) {
        return length * width;
    }

    private static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    private static void resolvePriority(long value) {
        System.out.println("Resolution priority: Widened int to long -> " + value);
    }

    private static void resolvePriority(Integer value) {
        System.out.println("Resolution priority: Autoboxed int to Integer -> " + value);
    }

    // --- Varargs Helper (Must be the last parameter) ---
    private static int sumAll(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    // --- Recursion Helpers ---
    private static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base case prevents StackOverflowError
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    private static long power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }
}