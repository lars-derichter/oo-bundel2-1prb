package staticOefeningen;

public class TestStaticOefeningen {
  static void main(String[] args) {
    // We hebben geen object nodig omdat de methoden uit StaticOefeningen
    // allemaal klassenmethoden zijn en ze static in hun signatuur hebben
    String[] namen = { "Lars", "Krzysztof", "Yazan", "Joshue"};

    System.out.println("*** Test  printNamenAlfabetisch");
    StaticOefeningen.printNamenAlfabetisch(namen);
    System.out.println();
    // Lars en Anna: allebei 4 letters, Krzysztof en Sebastian: allebei 9
    // -> allebei printen
    String[] namenGelijk = { "Lars", "Krzysztof", "Anna", "Yazan", "Joshue", "Sebastian"};
    System.out.println("*** Test printKortsteNaam");
    StaticOefeningen.printKortsteNaam(namen);
    System.out.println("-- bij gelijke lengte:");
    StaticOefeningen.printKortsteNaam(namenGelijk);
    System.out.println();
    System.out.println("*** Test printLangsteNaam");
    StaticOefeningen.printLangsteNaam(namen);
    System.out.println("-- bij gelijke lengte:");
    StaticOefeningen.printLangsteNaam(namenGelijk);
    System.out.println();
    System.out.println("*** Test telWoorden");
    String[] woorden = { "Lars", "Yazan", "Lars", "Anna", "Yazan", "Lars"};
    // verwacht: [Lars: 3, Yazan: 2, Anna: 1]
    System.out.println(StaticOefeningen.telWoorden(woorden));
    System.out.println();
    // de cursus maakt hier een object, wij niet: de methode is static
    System.out.println("*** Test isGeldigRekeningNummer");
    System.out.println("correct");
    System.out.println(StaticOefeningen.isGeldigRekeningNummer("BE44 2300 7216 0845")); //true
    System.out.println(StaticOefeningen.isGeldigRekeningNummer("BE68 5390 0754 7034")); //true
    System.out.println(StaticOefeningen.isGeldigRekeningNummer("BE69 7331 2345 6778")); //true
    System.out.println("2 keer niet correct wegens fout formaat: ");
    System.out.println(StaticOefeningen.isGeldigRekeningNummer("44 2300 7216 0888")); //false fout formaat
    System.out.println(StaticOefeningen.isGeldigRekeningNummer("44230072160888")); //false fout formaat
    System.out.println("niet correct wegens foute rest");
    System.out.println(StaticOefeningen.isGeldigRekeningNummer("BE44 2300 7216 0888")); //false foute rest
  }
}
