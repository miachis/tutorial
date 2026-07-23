package com.miachi;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDataStructure {
//    An array list is like a resizeable array
    public static void main (String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Mercedes Benz");
        cars.add("Jetour");
        cars.add("Highlander");
        cars.add("Urus");

        cars.add(0, "AMG GLE"); // addFirst() does the same

        String thirdCar = cars.get(3);
        System.out.println(thirdCar);
    }
}
