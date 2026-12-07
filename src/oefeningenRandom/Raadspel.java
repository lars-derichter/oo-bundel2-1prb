package oefeningenRandom;

import javax.swing.JOptionPane;
import java.util.Random;

public class Raadspel {
  // attribuut: één Random-object voor alle beurten
  private Random random = new Random();

  // Oefening 4.1
  // speelRaadspel
  // speler raadt een getal van 1 tem 6, max 3 kansen
  // returnt de score: 6, 5, 4 of 0 punten
  public int speelRaadspel() {
    int teRaden = random.nextInt(6) + 1; // nextInt(6) -> 0 tem 5, dus +1
    int aantalPogingen = 0;
    boolean geraden = false;

    // stoppen als geraden OF na 3 pogingen
    while (!geraden && aantalPogingen < 3) {
      int gok = Integer.parseInt(JOptionPane.showInputDialog("Raad een getal van 1 tem 6"));
      // validatie: opnieuw vragen zolang niet 1-6
      // telt niet als poging: aantalPogingen pas na deze lus +1
      while (gok < 1 || gok > 6) {
        gok = Integer.parseInt(JOptionPane.showInputDialog("Fout! Geef een getal van 1 tem 6"));
      }
      aantalPogingen++;
      if (gok == teRaden) {
        geraden = true;
      }
    }

    System.out.println("Aantal keer geraden: " + aantalPogingen);

    int score = 0; // niet geraden -> 0 punten
    if (geraden) {
      // 1 poging -> 6, 2 -> 5, 3 -> 4, dus 7 - pogingen
      score = 7 - aantalPogingen;
    }
    return score;
  }

  // Oefening 4.2
  // spelen
  // speelt het raadspel tot de speler stopt of na 10 beurten
  // en toont dan de eindstand
  public void spelen() {

  }
}
