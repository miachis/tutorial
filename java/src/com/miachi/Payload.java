package com.miachi;

interface Jwt {
    public String getToken();
    public String email = "smiachi10@gmail.com";
}

public class Payload implements Jwt {
    public String getToken() {
        return "Token";
    }

    public String getEmail() {
        return email;
    }

    public static void main (String[] args) {
        Payload token = new Payload();

        System.out.println(token.getEmail());
        System.out.println(token.getToken());
    }
}