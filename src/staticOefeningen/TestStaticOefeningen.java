package staticOefeningen;

public class TestStaticOefeningen {
  static void main(String[] args) {
    // We hebben geen object nodig omdat de methoden uit StaticOefeningen
    // allemaal klassenmethoden zijn en ze static in hun signatuur hebben
    String[] namen = { "Lars", "Krzysztof", "Yazan", "Joshue"};

    System.out.println("*** Test  printNamenAlfabetisch");
    StaticOefeningen.printNamenAlfabetisch(namen);
  }
}
