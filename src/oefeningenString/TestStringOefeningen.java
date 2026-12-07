package oefeningenString;

public class TestStringOefeningen {
  static void main(String[] args) {
    StringOefeningen so = new StringOefeningen();

    System.out.println("*** Test printLowerUpperCase");
    so.printLowerUpperCase("Lars");
    System.out.println();
    System.out.println("*** Test schrapLeestekensSpaties");
    System.out.println(so.schrapLeestekensSpaties(" Hallo\t ik ben: 'Lars De Richter'\n" +
      ", en ik roep soms heel hard!?! Dat is lastig."));
    System.out.println();
    System.out.println("*** Test printKlinkerSpatie");
    so.printKlinkerSpatie("Niemand weet hoe ik heet, maar ik heb het koud.");
    System.out.println();
    System.out.println("*** Test isPalindroom");
    System.out.println("lepel: " + so.isPalindroom("lepel"));
    System.out.println("effe: " +  so.isPalindroom("effe"));
    System.out.println("hallo: " +  so.isPalindroom("hallo"));
    System.out.println();
    System.out.println("*** Test printWoorden");
    so.printWoorden("Het is WK");
    System.out.println();
    System.out.println("*** Test printGemiddeldAantalLetters");
    // 3 + 2 + 2 = 7 letters, 3 woorden -> 2.333...
    System.out.println(so.printGemiddeldAantalLetters("Het is WK"));
    // leestekens tellen niet mee: 3 + 4 = 7 letters, 2 woorden -> 3.5
    System.out.println(so.printGemiddeldAantalLetters("Hey, Lars!"));
  }
}
