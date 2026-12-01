package oefeningenRandom;

public class TestRandomOefeningen {
  static void main(String[] args) {
    RandomOefeningen r = new RandomOefeningen();

    System.out.println("*** Test genereerTotEnMet");
    System.out.println("Getal van 1 tem 5: " + r.genereerTotEnMet(5));
    System.out.println("Getal van 1 tem 10: " + r.genereerTotEnMet(10));
  }
}
