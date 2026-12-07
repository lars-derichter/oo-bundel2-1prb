package oefeningenRandom;

import javax.swing.JOptionPane;
import java.util.ArrayList;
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
    // ArrayList kan geen int bevatten -> wrapper-klasse Integer
    // add(score) met een int: Java zet die zelf om naar Integer
    ArrayList<Integer> punten = new ArrayList<>();
    boolean doorgaan = true;

    // stoppen als speler niet meer wil OF na 10 beurten
    while (doorgaan && punten.size() < 10) {
      int score = speelRaadspel();
      punten.add(score);
      JOptionPane.showMessageDialog(null, "Je score: " + score);

      // na beurt 10 niet meer vragen: lus stopt toch
      if (punten.size() < 10) {
        String antwoord = JOptionPane.showInputDialog("Nog eens spelen? (JA/NEE)");
        // alles behalve JA -> stoppen
        if (!antwoord.equals("JA")) {
          doorgaan = false;
        }
      }
    }

    // totaal: telpatroon over de lijst
    int totaal = 0;
    for (int p : punten) { // Integer -> int: ook automatisch
      totaal += p;
    }

    // eindstand opbouwen in één String, \n = nieuwe regel
    String eindstand = "Dit is de eindstand:\n";
    eindstand += "Totaal: " + totaal + "\n";
    eindstand += "========================\n";
    eindstand += "Punten per beurt:\n";
    // gewone for: index nodig voor het beurtnummer
    for (int i = 0; i < punten.size(); i++) {
      eindstand += "beurt " + (i + 1) + ": " + punten.get(i) + "\n"; // index 0 = beurt 1
    }
    eindstand += "========================\n";

    // beurten met 6 punten, gescheiden door ", "
    String besteBeurten = "";
    for (int i = 0; i < punten.size(); i++) {
      if (punten.get(i) == 6) {
        // komma alleen als er al een beurt in staat -> geen komma vooraan of achteraan
        if (!besteBeurten.equals("")) {
          besteBeurten += ", ";
        }
        besteBeurten += (i + 1);
      }
    }
    eindstand += "Beurten met de hoogste score: " + besteBeurten;

    JOptionPane.showMessageDialog(null, eindstand);
  }
}
