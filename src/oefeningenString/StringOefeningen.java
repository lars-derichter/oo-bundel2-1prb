package oefeningenString;

public class StringOefeningen {

  // Oefening 1
  // Methode die een woord eerst in allemaal kleine letters
  // en dan in allemaal hoofdletters print
  public void printLowerUpperCase(String woord) {
    System.out.println(woord.toLowerCase());
    System.out.println(woord.toUpperCase());
  }

  // Oefening 2
  // schrapLeestekensSpaties(String zin): schrapt alle leestekens en spaties uit de zin
  public String schrapLeestekensSpaties(String zin) {
    return zin.replaceAll("[\\s.,;:?!'\"]", "");
  }

  // Oefening 3
  // printKlinkerSpatie
  // Vervang alle klinkers in en string door een spatie en print de string
  public void printKlinkerSpatie(String woord) {
    woord = woord.replaceAll("[aeiou]", " ");
    System.out.println(woord);
  }

  // Oefening 4
  // isPalindroom(String woord):
  // returnt true als het woord een palindroom is: dus als het achterstevoren
  // hetzelfde is als normaal, bijv. lepel
  public boolean isPalindroom(String woord) {
    boolean palindroom = true;
    // we vergelijken de eerste met de laatste, tweede met de voorlaatste etc.
    // voor lepel -> l met l en e met e
    // lepel heeft oneven letters de middelste is altijd zichzelf, dus oke dat we daar
    // niet naar kijken. Dus lus moet helft van woordlengte aantal keer lopen
    for (int i = 0; i < woord.length() / 2; i++) {
      if (woord.charAt(i) != woord.charAt(woord.length() - 1 - i)) {
        // bij lepel: l is 0, laatste is 4 (length - 1 - 0)
        // e is 1, voorlaatste is 3 (length - 1 - 1)
        palindroom = false;
      }
    }
    return palindroom;
  }

  // Oefening 5
  // printWoorden(String zin)
  // print elk woord van de zin op een nieuwe regel
  public void printWoorden(String zin) {
    // split(" "): knipt de zin op elke spatie -> array van woorden
    // "Het is WK" -> {"Het", "is", "WK"}
    String[] woorden = zin.split(" ");
    for (String woord : woorden) {
      System.out.println(woord);
    }
  }

  // Oefening 6
  // printGemiddeldAantalLetters(String zin)
  // returnt het gemiddelde aantal letters per woord
  public double printGemiddeldAantalLetters(String zin) {
    String[] woorden = zin.split(" "); // zelfde truc als oefening 5
    int aantalLetters = 0;
    for (String woord : woorden) {
      // leestekens zijn geen letters: hergebruik oefening 2
      aantalLetters += schrapLeestekensSpaties(woord).length();
    }
    // int / int = int: 7 / 3 -> 2 i.p.v. 2.333...
    // dus eerst casten naar double
    return (double) aantalLetters / woorden.length;
  }
}
