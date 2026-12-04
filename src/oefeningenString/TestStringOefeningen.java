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
  }
}
