package oefeningenRandom;

public class TestRandomOefeningen {
  static void main(String[] args) {
    RandomOefeningen r = new RandomOefeningen();

    System.out.println("*** Test genereerTotEnMet");
    System.out.println("Getal van 1 tem 5: " + r.genereerTotEnMet(5));
    System.out.println("Getal van 1 tem 10: " + r.genereerTotEnMet(10));
    System.out.println();
    System.out.println("*** Test genereerMinMax");
    System.out.println("Getal van 2 tot 6: " + r.genereerMinMax(2, 6));
    System.out.println();
    System.out.println("*** Test genereerGetal");
    System.out.println("getal: " + r.genereerGetal());
    System.out.println("*** Test trekking");
    System.out.println("trekking: " + r.trekking());
  }
}
