package staticOefeningen;

// hulpklasse voor oefening 7.4: één woord + hoe vaak het voorkomt
public class WoordAantal {
  private String woord;
  private int aantalKeer;

  // nieuw woord gevonden -> komt al 1 keer voor
  public WoordAantal(String woord) {
    this.woord = woord;
    this.aantalKeer = 1;
  }

  public String getWoord() {
    return woord;
  }

  public int getAantalKeer() {
    return aantalKeer;
  }

  // woord nog eens gevonden -> 1 erbij
  public void verhoogAantal() {
    aantalKeer++;
  }

  @Override
  public String toString() {
    return woord + ": " + aantalKeer;
  }
}
