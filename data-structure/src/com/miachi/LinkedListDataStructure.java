package com.miachi;

import java.util.LinkedList;

public class LinkedListDataStructure {
    static void main (String[] args) {
        LinkedList<String> cars = new LinkedList<>();
        cars.add("Mercedes Benz");
        cars.add("BMW");
        cars.add("Highlander");
        cars.add("Urus");

        // Linked list and Array List implement the List interface
        System.out.println(cars);
    }
}
