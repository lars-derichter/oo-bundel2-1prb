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
    return false;
  }
}
