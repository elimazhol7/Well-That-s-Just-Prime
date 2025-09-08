package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class FactorizerTest {
  @Test
  void itReturnsAnEmptyListForZero() {
    Factorizer factorizer = new Factorizer();
    assertEquals(new ArrayList<Integer>(), factorizer.primeFactors(0));
  }

  @Test
  void itReturnsAnEmptyListForOne() {
    Factorizer factorizer = new Factorizer();
    assertEquals(new ArrayList<Integer>(), factorizer.primeFactors(1));
  }

  @Test
  void itReturnsPrimeFactorsForCompositeNumber() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(2); expected.add(2); expected.add(5); expected.add(5);
    assertEquals(expected, factorizer.primeFactors(100));
  }

  @Test
  void itReturnsPrimeFactorsForPrimeNumber() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(17);
    assertEquals(expected, factorizer.primeFactors(17));
  }

  @Test
  void itReturnsPrimeFactorsForSmallComposite() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(3); expected.add(3);
    assertEquals(expected, factorizer.primeFactors(9));
  }

  @Test
  void itReturnsPrimeFactorsForTen() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(2); expected.add(5);
    assertEquals(expected, factorizer.primeFactors(10));
  }

  @Test
  void itReturnsPrimeFactorsForThirtyFive() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(5); expected.add(7);
    assertEquals(expected, factorizer.primeFactors(35));
  }

  @Test
  void itReturnsPrimeFactorsForTwentyFour() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(2); expected.add(2); expected.add(2); expected.add(3);
    assertEquals(expected, factorizer.primeFactors(24));
  }
}
