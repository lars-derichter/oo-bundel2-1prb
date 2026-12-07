package oefeningenRandom;

public class TestRaadspel {
  static void main(String[] args) {
    Raadspel raadspel = new Raadspel();

    // spelen() roept zelf speelRaadspel() op, dus dit test beide methoden
    System.out.println("*** Test spelen");
    raadspel.spelen();
  }
}
