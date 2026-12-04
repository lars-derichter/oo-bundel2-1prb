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
}
