package oefeningenRandom;

import java.util.Random;

public class RandomVoorbeeld {
  static void main(String[] args) {
    Random r = new Random();
    int i = r.nextInt(20); // getal van 0 tem. 19
    System.out.println("Het getal is: " + i);
  }
}
