package ru.kobzhasarov.weapon;

public abstract class Weapon {

  protected int bullets;
  private final int maxBullets;

  protected Weapon(int maxBullets) {
    if (maxBullets <= 0) {
      throw new IllegalArgumentException("maxBullets <= 0");
    }
    this.maxBullets = maxBullets;
    this.bullets = 0;
  }

  public int getBullets() {
    return bullets;
  }

  public int getMaxBullets() {
    return maxBullets;
  }

  public boolean isLoaded() {
    return bullets > 0;
  }

  public void shoot() {
    if (bullets > 0) {
      bullets--;
      System.out.print("Бах!");
    } else {
      System.out.print("Клац!");
    }
  }

  protected int reload(int bulletsToLoad) {
    if (bulletsToLoad < 0) {
      throw new IllegalArgumentException("Количество патронов < 0");
    }

    int free = maxBullets - bullets;
    int loaded = Math.min(free, bulletsToLoad);
    bullets += loaded;

    return bulletsToLoad - loaded;
  }

  protected int unload() {
    int removed = bullets;
    bullets = 0;
    return removed;
  }
}
