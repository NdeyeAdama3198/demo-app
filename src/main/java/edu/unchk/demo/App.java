package edu.unchk.demo;

public class App {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

    public static String greet(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return "Bonjour !";
        }
        return "Bonjour, " + nom.trim() + " !";
    }
}
