// Spliterator is an interface used to traverse and partition elements of a source (like a collection or stream).
// Useful for parallel processing by splitting chunks of data across multiple threads.

package com.epam.campus;

import java.util.HashSet;
import java.util.Set;
import java.util.Spliterator;

public class ExamSpliteratorApp {
    public static void main(String[] args) {
        Set<String> exams = new HashSet<>();
        exams.add("Java Programming");
        exams.add("Data Structures");
        exams.add("Operating Systems");
        exams.add("Computer Networks");

        // Obtain a Spliterator from the HashSet collection
        Spliterator<String> spliterator1 = exams.spliterator();

        // trySplit() divides part of the elements to a new Spliterator for parallel processing
        Spliterator<String> spliterator2 = spliterator1.trySplit();

        System.out.println("Processing first partition (spliterator1):");
        spliterator1.forEachRemaining(System.out::println);

        if (spliterator2 != null) {
            System.out.println("\nProcessing second partition (spliterator2):");
            spliterator2.forEachRemaining(System.out::println);
        }
    }
}