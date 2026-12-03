package com.anant.lab.core.basics;

import java.util.Scanner;

public class OperatorsDemo {

    public static void main(String[] args) {
        // 1. Unary Operators
        int count = 5;
        System.out.println("Post-increment (count++): " + (count++)); // prints 5, then becomes 6
        System.out.println("Pre-increment (++count): " + (++count));   // becomes 7, then prints 7

        // 2. Assignment Operators
        int total = 10;
        total += 5; // total = total + 5 (15)
        total *= 2; // total = total * 2 (30)
        System.out.println("After compound assignments: " + total);

        // 3. Relational & Logical Operators
        int age = 25;
        boolean hasId = true;
        System.out.println("Eligible (age >= 18 && hasId): " + (age >= 18 && hasId));

        // 4. Ternary Operator
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Ternary status: " + status);

        // 5. Bitwise Operators
        int p = 6; // binary: 0110
        int q = 3; // binary: 0011
        System.out.println("Bitwise AND (6 & 3): " + (p & q)); // 0010 -> 2
        System.out.println("Bitwise OR  (6 | 3): " + (p | q)); // 0111 -> 7
        System.out.println("Left Shift  (6 << 1): " + (p << 1)); // 1100 -> 12

        // 6. Interactive Arithmetic & Modulus via Scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter first number (a): ");
        int a = scanner.nextInt();

        System.out.print("Enter second number (b): ");
        int b = scanner.nextInt();

        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));

        if (b != 0) {
            System.out.println("Division (a / b): " + ((double) a / b));
            System.out.println("Modulus / Remainder (a % b): " + (a % b));
        } else {
            System.out.println("Division & Modulus: Cannot divide by zero.");
        }

        // 6. Strict Left-to-Right Operand Evaluation
        int val = 2;
        int evalResult = val + (val = 5); // Left 'val' (2) is evaluated BEFORE right assignment (5)
        System.out.println("Left-to-right evaluation (2 + (val = 5)): " + evalResult); // 7

        // 7. Compound Assignment Hidden Narrowing Cast
        byte smallByte = 10;
        // smallByte = smallByte + 5; // Compile error: int cannot be assigned to byte without cast
        smallByte += 5;               // Compiles! '+=' includes an implicit (byte)(smallByte + 5) cast
        System.out.println("Compound assignment on byte (10 += 5): " + smallByte);

        // 8. Short-Circuiting (&& and || skip right side if left side decides the outcome)
        String nullableText = null;
        if (nullableText != null && nullableText.length() > 0) {
            System.out.println("Not empty");
        } else {
            System.out.println("Short-circuit prevented NullPointerException!");
        }

        // 9. Equality (==): Compares values for primitives, memory references for objects
        String s1 = new String("Java");
        String s2 = new String("Java");
        System.out.println("String == (reference check): " + (s1 == s2));         // false (different objects)
        System.out.println("String .equals() (content):  " + s1.equals(s2));     // true (same text)

        // 10. Unsigned Right Shift (>>>) vs Signed Right Shift (>>)
        int negative = -8;
        System.out.println("Signed right shift (-8 >> 1):    " + (negative >> 1));  // -4 (preserves sign bit)
        System.out.println("Unsigned right shift (-8 >>> 1): " + (negative >>> 1)); // 2147483644 (fills left with 0)

        scanner.close();
    }
}