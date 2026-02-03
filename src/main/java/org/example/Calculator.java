package org.example;

public class Calculator {
    public double divide(int a, int b){
        if(b == 0) throw new IllegalArgumentException("Division by zero");
        return (double)a/b;
    }
}
