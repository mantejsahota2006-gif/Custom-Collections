package com.pluralsight;

import java.time.LocalDate;

public class Program {
    public static void main(String[] args) {
        // Integer list test
        FixedList<Integer> numbers = new FixedList<>(3);
        numbers.add(10);
        numbers.add(3);
        numbers.add(92);
        // This should throw an exception
        try {
            numbers.add(43);
        } catch (Exception e) {
            System.out.println("Error adding number: " + e.getMessage());
        }
        System.out.println("Number list size: " + numbers.getItems().size());

        // LocalDate list test
        FixedList<LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
        try {
            // This should fail
            // NOTE: we can't add an int (15) to a FixedList<LocalDate> — it’s a type mismatch
            dates.add(LocalDate.of(2025, 11, 3));
        } catch (Exception e) {
            System.out.println("Error adding date: " + e.getMessage());
        }

        System.out.println("Date list size: " + dates.getItems().size());
    }
}