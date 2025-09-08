package org.example;

public class App {
  public static void main(String[] args) {
    Factorizer factorizer = new Factorizer();
    int[] testNumbers = {0, 1, 9, 10, 17, 24, 35, 100};
    for (int n : testNumbers) {
      System.out.println("Prime factors of " + n + ": " + factorizer.primeFactors(n));
    }
  }
}
