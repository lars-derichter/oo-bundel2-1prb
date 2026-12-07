package staticOefeningen;

import java.util.ArrayList;
import java.util.Arrays;

public class StaticOefeningen {
  // We spreken af dat we deze oefeningen static maken, ook al staat het
  // anders in de cursus

  // Oefening 7.1
  // printNamenAlfabetisch
  // Deze methode print de namen uit de array onder elkaar in alfabetische
  // volgorde
  public static void printNamenAlfabetisch(String[] namen) {
    // Arrays.sort: klassenmethode (static) van Arrays -> geen object nodig
    // let op: sorteert de array zelf, de originele volgorde is weg
    Arrays.sort(namen);
    for (String naam : namen) {
      System.out.println(naam);
    }
    // korter, maar alles op één regel: [Joshue, Krzysztof, Lars, Yazan]
    // System.out.println(Arrays.toString(namen));
  }

  // Oefening 7.2
  // kortsteNaam
  // deze methode print de kortste naam uit de array namen
  public static void printKortsteNaam(String[] namen) {
    // stap 1: kortste lengte zoeken (minimumpatroon)
    // start met de eerste naam, niet met 0: niets is korter dan 0
    int kortste = namen[0].length();
    for (String naam : namen) {
      if (naam.length() < kortste) {
        kortste = naam.length();
      }
    }
    // stap 2: alle namen met die lengte printen
    // meerdere namen even kort -> allemaal printen
    for (String naam : namen) {
      if (naam.length() == kortste) {
        System.out.println(naam);
      }
    }
  }

  // Oefening 7.3
  // langsteNaam
  // deze methode print de langste naam uit de array namen
  public static void printLangsteNaam(String[] namen) {
    // zelfde aanpak als 7.2, maar > i.p.v. < (maximumpatroon)
    int langste = namen[0].length();
    for (String naam : namen) {
      if (naam.length() > langste) {
        langste = naam.length();
      }
    }
    for (String naam : namen) {
      if (naam.length() == langste) {
        System.out.println(naam);
      }
    }
  }

  // Oefening 7.4
  // telWoorden
  // returnt een ArrayList met elk uniek woord en hoe vaak het voorkomt
  public static ArrayList<WoordAantal> telWoorden(String[] woorden) {
    ArrayList<WoordAantal> telling = new ArrayList<>();
    for (String woord : woorden) {
      // zoekpatroon: staat dit woord al in de telling?
      boolean gevonden = false;
      for (WoordAantal wa : telling) {
        // Strings vergelijken: equals, niet ==
        if (wa.getWoord().equals(woord)) {
          wa.verhoogAantal(); // al gezien -> 1 erbij
          gevonden = true;
        }
      }
      // niet gevonden -> nieuw woord, constructor zet aantal op 1
      if (!gevonden) {
        telling.add(new WoordAantal(woord));
      }
    }
    return telling;
  }

  // Oefening 8
  // isGeldigRekeningNummer
  // returnt true als rekeningNr een geldig Belgisch rekeningnummer is:
  // formaat BE00 0000 0000 0000 en eerste 10 cijfers na BE00 % 97 == laatste 2
  public static boolean isGeldigRekeningNummer(String rekeningNr) {
    boolean geldig = false;
    // stap 1: formaat checken met regex
    // BE, 2 cijfers, spatie, 4 cijfers, spatie, 4 cijfers, spatie, 4 cijfers
    if (rekeningNr.matches("BE\\d{2} \\d{4} \\d{4} \\d{4}")) {
      // stap 2: pas rekenen als formaat ok, anders mislukt parseLong
      // posities in "BE44 2300 7216 0845":
      // 0-3 BE44, 4 spatie, 5-8 2300, 9 spatie, 10-13 7216, 14 spatie, 15-18 0845
      // substring(begin, einde): einde telt niet mee
      String tienCijfers = rekeningNr.substring(5, 9) + rekeningNr.substring(10, 14)
        + rekeningNr.substring(15, 17); // "2300" + "7216" + "08"
      String controle = rekeningNr.substring(17); // "45": van 17 tot het einde

      // 10 cijfers past niet in int (max 2147483647) -> long
      long getal = Long.parseLong(tienCijfers);
      int rest = Integer.parseInt(controle);
      // geldig als rest van deling door 97 == laatste 2 cijfers
      if (getal % 97 == rest) {
        geldig = true;
      }
    }
    return geldig;
  }
}
