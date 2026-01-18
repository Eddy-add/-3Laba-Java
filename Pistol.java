package ru.kobzhasarov.weapon;

public class Pistol extends Weapon {

  public Pistol(int maxBullets) {
    super(maxBullets);
  }

  public int reloadMagazine(int bulletsToLoad) {
    return reload(bulletsToLoad);
  }

  public int unloadMagazine() {
    return unload();
  }

  @Override
  public String toString() {
    return "Пистолет: " + bullets + "/" + getMaxBullets()
        + " | заряжен: " + (isLoaded() ? "да" : "нет");
  }
}
