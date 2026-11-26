package edu.unchk.demo;

public class Calculatrice {

    public double add(double a, double b) {
        return a + b;
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculatrice calc = new Calculatrice();
        System.out.println("add(10, 5) = " + calc.add(10, 5));
        System.out.println("divide(10, 2) = " + calc.divide(10, 2));
        try {
            calc.divide(10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("divide(10, 0) -> Exception : " + e.getMessage());
        }
    }
}
