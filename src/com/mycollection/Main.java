/**
 *  Java program to store numbers in order they were added to a collection.
 */

package com.mycollection;

import java.util.ArrayList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        List<Integer> numbers = new ArrayList<>();

        // Add.
        numbers.add(1);
        numbers.add(4);
        numbers.add(2);
        numbers.add(3);
        numbers.add(5);

        // Display.
        System.out.println(numbers); // Output: [1, 4, 2, 3, 5]

        //Update.
        numbers.add(6);

        // Display.
        System.out.println(numbers); // Output: [1, 4, 2, 3, 5, 6]

        // Clear.
        numbers.clear();

    }
}