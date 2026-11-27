package edu.unchk.demo;

public class Calculatrice {

    public double add(double a, double b) {
        return requireFiniteResult(a, b, a + b);
    }

    public double subtract(double a, double b) {
        return requireFiniteResult(a, b, a - b);
    }

    public double multiply(double a, double b) {
        return requireFiniteResult(a, b, a * b);
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return requireFiniteResult(a, b, a / b);
    }

    private double requireFiniteResult(double a, double b, double result) {
        if (!Double.isFinite(a) || !Double.isFinite(b)) {
            throw new IllegalArgumentException("Les opérandes doivent être des nombres finis");
        }
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Le résultat dépasse les limites numériques");
        }
        return result == 0.0 ? 0.0 : result;
    }

    public static void main(String[] args) {
        Calculatrice calc = new Calculatrice();
        System.out.println("add(10, 5) = " + calc.add(10, 5));
        System.out.println("subtract(10, 5) = " + calc.subtract(10, 5));
        System.out.println("multiply(10, 5) = " + calc.multiply(10, 5));
        System.out.println("divide(10, 2) = " + calc.divide(10, 2));
        try {
            calc.divide(10, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("divide(10, 0) -> Exception : " + e.getMessage());
        }
    }
}
