package edu.unchk.demo;

public class App {

    public static void main(String[] args) {
        String nom = args.length == 0 ? "" : String.join(" ", args);
        System.out.println(greet(nom));
    }

    public static String greet(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return "Bonjour !";
        }
        return "Bonjour, " + nom.trim() + " !";
    }
}
