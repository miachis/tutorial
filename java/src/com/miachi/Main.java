package com.miachi;

import java.util.Scanner;
import java.time.LocalDateTime;

public class Main {
    public static void main (String[] args) {
        Human solomon = new Human("Solomon");
        System.out.println(solomon.getName());

        Alien messi = new Alien("Messi");
        System.out.println(messi.getEyes());

        Scanner myScanner = new Scanner(System.in);
        System.out.println("Enter username:");

        String username = myScanner.nextLine();
        System.out.println("Username is " + username);
    }
}
