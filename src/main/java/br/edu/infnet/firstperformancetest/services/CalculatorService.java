package br.edu.infnet.firstperformancetest.services;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculatorService {

    private final int scale;
    private final RoundingMode mode;
    private final boolean failOnDivideByZero;

    public CalculatorService(int scale, RoundingMode mode, boolean failOnDivideByZero) {
        this.scale = scale;
        this.mode = mode;
        this.failOnDivideByZero = failOnDivideByZero;
    }


    private BigDecimal toBigDecimal(double value) {
        return BigDecimal.valueOf(value);
    }

    private double round(BigDecimal value) {
        return value.setScale(scale, mode).doubleValue();
    }

    public double sum(double a, double b) {
        return round(toBigDecimal(a).add(toBigDecimal(b)));
    }

    public double subtraction(double a, double b) {
        return round(toBigDecimal(a).subtract(toBigDecimal(b)));
    }

    public double multiplication(double a, double b) {
        return round(toBigDecimal(a).multiply(toBigDecimal(b)));
    }

    public double division(double a, double b) {
        if (b == 0.0) {
            if (failOnDivideByZero) {
                throw new ArithmeticException("Division by zero");
            }
            return a >= 0 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
        return toBigDecimal(a).divide(toBigDecimal(b), scale, mode).doubleValue();
    }

    public double pow(double a, double b) {

        if (b == Math.rint(b)) {
            int n = (int) b;
            if (n >= 0) {
                return round(toBigDecimal(a).pow(n));
            } else {
                BigDecimal pos = toBigDecimal(a).pow(-n);
                return toBigDecimal(1.0).divide(pos, scale, mode).doubleValue();
            }
        }
        return round(toBigDecimal(Math.pow(a, b)));
    }
}
