package com.example;

public class NumberAnalyzer {
    /**
     * Returns the sum of positive numbers in the inclusive range [start, end].
     * The loop and branch make this method suitable for statement/path coverage.
     */
    public int sumPositive(int start, int end) {
        int sum = 0;
        for (int i = start; i <= end; i++) {
            if (i > 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        NumberAnalyzer analyzer = new NumberAnalyzer();
        System.out.println(analyzer.sumPositive(-2, 3));
    }
}
