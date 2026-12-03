package com.anant.lab.core.basics;

public class ConsoleOutputDemo {

    public static void main(String[] args) {
        // 1. print() keeps the cursor on the same line
        System.out.print("Hello ");
        System.out.print("Java");
        System.out.println(); // prints a blank new line

        // 2. println() prints the text and moves to the next line
        System.out.println("Line 1: Learning Backend Development");
        System.out.println("Line 2: Starting from Core Java");

        // 3. printf() formats values using placeholders (%s = String, %d = int, %.2f = 2 decimal places)
        String topic = "Operators";
        int day = 1;
        double progress = 12.5;
        System.out.printf("Topic: %s | Day: %d | Progress: %.2f%%%n", topic, day, progress);

        // 4. Common Escape Sequences
        System.out.println("Tab space:\tIndented text");
        System.out.println("New line:\nSecond line");
        System.out.println("Double quotes: \"Java is statically typed\"");
    }
}