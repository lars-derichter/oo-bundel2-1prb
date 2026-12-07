package staticOefeningen;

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

  }

  // Oefening 7.3
  // langsteNaam
  // deze methode print de langste naam uit de array namen
  public static void printLangsteNaam(String[] namen) {

  }
}
