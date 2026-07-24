package com.miachi;

import java.util.HashMap;

public class HashMapDataStructure {
    static void main (String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();

        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate
        capitalCities.put("USA", "Washington DC");

        for (String i : capitalCities.values()) {
            System.out.println(i);
        }

        //TreeMap sorts the elements in the map by the keys
    }
}
