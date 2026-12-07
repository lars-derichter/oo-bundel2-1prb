package oefeningenRandom;

import java.util.ArrayList;
import java.util.Random;

public class RandomOefeningen {
  // 0. Hebben we een attribuut nodig? Zo ja welk?
  private Random random = new Random();


  // 1. genereerTotEnMet
  // methode die een getal genereert van 1 tot en met de parameter
  public int genereerTotEnMet(int max) {
    return random.nextInt(max) + 1;
    // bijv genereeTotEnMet(5) ->  1, 2, 3, 4 of 5
    // en nextInt(5) -> 0, 1, 2, 3, 4 dus +1 nodig
  }

  // 2. genereerMinMax
  // methode die een getal genereert tussen min en max (inclusief)
  // bijv. genereerMinMax(2, 6) -> 2, 3, 4, 5 of 6
  public int genereerMinMax(int min, int max) {
    return random.nextInt(max-min+1) + min;
    // bijv 2, 3, 4, 5, 6 > 0, 1, 2, 3, 4
    // reeks van 5 cijfers:
    // nextInt(5) == nextInt(6-2+1) == nextInt(max-min+1)
    // 2 erbij tellen om van 0 -> 2 dus + min
  }

  // 3. Lotto
  // 3.1 genereerGetal()
  // methode die een getal van 1-45 genereert (inclusief)
  public int genereerGetal() {
    return random.nextInt(45) + 1;
  }

  // 3.2 trekking()
  // methode die een ArrayList returnt met 7 unieke getallen van 1-45 (inclusief)
  public ArrayList<Integer> trekking() {
    ArrayList<Integer> trekking = new ArrayList<>();
    while (trekking.size() < 7) { // we blijven getallen genereren tot er 7 in de lijst zitten
      int getal = genereerGetal();
      if (! trekking.contains(getal)) { // we voegen getal alleen toe, als het nog niet in de lijst zit
        trekking.add(getal);
      }
    }
    // bonusgetal = laatste getal, dus index size() - 1 (hier 6)
    System.out.println("Bonusgetal: " + trekking.get(trekking.size() - 1));
    return trekking;
  }
}
