package com.anant.lab.core.basics;

import java.math.BigDecimal;

public class DataTypesAndCastingDemo {

    public static void main(String[] args) {
        // 1. The 8 Primitive Data Types
        byte byteVal = 127;                 // 8-bit (-128 to 127)
        short shortVal = 32000;             // 16-bit (-32,768 to 32,767)
        int intVal = 100000;                // 32-bit
        long longVal = 9000000000L;         // 64-bit (requires 'L' suffix)
        float floatVal = 19.99f;            // 32-bit decimal (requires 'f' suffix)
        double doubleVal = 99.9999;         // 64-bit decimal (default for decimals)
        char charVal = 'A';                 // 16-bit Unicode character
        boolean boolVal = true;             // true or false

        System.out.println("Primitives -> int: " + intVal + ", double: " + doubleVal + ", char: " + charVal + ", boolean: " + boolVal);

        // 2. Widening Casting (Automatic - smaller type to larger type, no data loss)
        int num = 50;
        long widerLong = num;
        double widerDouble = widerLong;
        System.out.println("Widening -> int " + num + " to double " + widerDouble);

        // 3. Narrowing Casting (Manual - larger type to smaller type, risk of overflow/truncation)
        double price = 45.89;
        int truncatedPrice = (int) price; // decimal part (.89) is dropped
        System.out.println("Narrowing double to int -> " + price + " becomes " + truncatedPrice);

        int outOfRange = 130;
        byte overflowedByte = (byte) outOfRange; // wraps around past 127 to -126
        System.out.println("Narrowing overflow -> int " + outOfRange + " becomes byte " + overflowedByte);

        // 4. Type Promotion in Expressions
        byte a = 40;
        byte b = 50;
        int promotedSum = a + b; // byte + byte automatically promotes to int during arithmetic
        double mixedResult = promotedSum * 1.5; // int * double promotes to double
        System.out.println("Type Promotion -> byte sum as int: " + promotedSum + ", mixed result: " + mixedResult);

        // 5. Local Variable Type Inference (var - Java 10+)
        var inferredText = "Java 17"; // compiler infers String
        var inferredCount = 10;       // compiler infers int
        System.out.println("var inference -> " + inferredText + " (" + inferredCount + ")");

        // 6. Floating-Point Precision vs. BigDecimal (Use BigDecimal for money/exact math)
        double d1 = 0.1;
        double d2 = 0.2;
        System.out.println("double (0.1 + 0.2)     -> " + (d1 + d2)); // 0.30000000000000004

        BigDecimal bd1 = new BigDecimal("0.1");
        BigDecimal bd2 = new BigDecimal("0.2");
        System.out.println("BigDecimal (0.1 + 0.2) -> " + bd1.add(bd2)); // exact 0.3
    }
}