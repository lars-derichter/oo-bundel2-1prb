package oefeningenRandom;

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

}
