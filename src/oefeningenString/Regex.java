package oefeningenString;

public class Regex {
  // returns true if the string matches exactly "true"
  public boolean isTrue(String s) {
    return s.matches("true");
  }

  // returns true if the string matches exactly "true" or "True"
  public boolean isTrueVersion2(String s) {
    return s.matches("[tT]rue");
  }

  // returns true if the string matches exactly "true" or "True"
  // or "yes" or "Yes"
  public boolean isTrueOrYes(String s) {
    return s.matches("[tT]rue|[yY]es");
  }

  public boolean isThreeNumbers(String s) {
    //return s.matches("[0-9]{3}");
    return s.matches("[\\d]{3}");
  }

  // returns true if the string consists of three letters
  public boolean isThreeLetters(String s) {
    //return s.matches("[\\D]{3}");
    return s.matches("[a-zA-Z]{3}");
  }
}
