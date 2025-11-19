package ru.hamming;

public class AppRunner {
    public static void main(String[] args) {
        ExpressionEvaluator expressionEvaluator = new ExpressionEvaluator();
        System.out.println(expressionEvaluator.evaluate("5 + -3"));
    }
}
