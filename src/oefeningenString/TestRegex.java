package oefeningenString;

public class TestRegex {
  static void main(String[] args) {
    Regex r = new Regex();

    System.out.println("*** Test isTrue");
    System.out.println("isTrue(\"true\") " + r.isTrue("true")); // true
    System.out.println("isTrue(\"True\") " + r.isTrue("True")); // false
    System.out.println("isTrue(\"abctrue \")" + r.isTrue("abctrue ")); // false
  }
}
