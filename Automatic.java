package ru.kobzhasarov.weapon;

public class Automatic extends Pistol {

  private final int rateOfFire;

  public Automatic() {
    super(30);
    this.rateOfFire = 30;
  }

  public Automatic(int maxBullets) {
    super(maxBullets);
    this.rateOfFire = maxBullets / 2;
  }

  public Automatic(int maxBullets, int rateOfFire) {
    super(maxBullets);
    if (rateOfFire < 0) {
      throw new IllegalArgumentException("Скорострельность не может быть отрицательной");
    }
    this.rateOfFire = rateOfFire;
  }

  public int getRateOfFire() {
    return rateOfFire;
  }

  public void shootSeconds(int seconds) {
    if (seconds < 0) {
      throw new IllegalArgumentException("Количество секунд не может быть отрицательным");
    }

    for (int second = 1; second <= seconds; second++) {
      System.out.print("Секунда " + second + ": ");

      for (int i = 0; i < rateOfFire; i++) {
        shoot();
      }

      System.out.println();
    }
  }


  @Override
  public String toString() {
    return "Автомат: " + getBullets() + "/" + getMaxBullets()
        + " патронов, скорострельность " + rateOfFire;
  }
}
