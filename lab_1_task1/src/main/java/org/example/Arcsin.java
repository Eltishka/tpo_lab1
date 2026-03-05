package org.example;

public record Arcsin(int n) {

    public Arcsin {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be greater than 0");
        }
    }

    public double run(double x) {
        if (x <= -1 || x >= 1) {
            throw new IllegalArgumentException("x must be between -1 and 1");
        }
        double arcsinValue = 0;
        for (int i = 0; i <= n; i++) {
            arcsinValue += calculateKoef(i) * Math.pow(x, 2 * i + 1);
        }
        return arcsinValue;
    }

    private double calculateKoef(int n) {
        double numerator = factorial(2L * n);

        double denominator = Math.pow(4.0, n) *
                Math.pow(factorial(n), 2) *
                (2L * n + 1);

        return numerator / denominator;
    }

    private long factorial(long n) {
        int factValue = 1;
        while (n > 0) {
            factValue *= n--;
        }
        return factValue;
    }
}
