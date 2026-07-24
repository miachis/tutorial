package com.miachi;

import java.util.HashSet;

public class HashSetDataStructure {
    static void main (String[] args) {
        //A HashSet is a collection of elements where every element is unique.
        // Implements the Set interface
        HashSet<String> cars = new HashSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW");  // Duplicate
        cars.add("Mazda");
        System.out.println(cars);
    }
}
