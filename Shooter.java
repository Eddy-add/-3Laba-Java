package ru.kobzhasarov.person;

import ru.kobzhasarov.weapon.Automatic;
import ru.kobzhasarov.weapon.Pistol;
import ru.kobzhasarov.weapon.Weapon;

public class Shooter {

  private String name;
  private Weapon weapon;

  // Имя обязательно при создании
  private static void validateName(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Имя не может быть пустым");
    }

    if (!name.matches("[А-Яа-яA-Za-z ]+")) {
      throw new IllegalArgumentException(
          "Имя должно содержать только буквы");
    }
  }

  public Shooter(String name) {
    validateName(name);
    this.name = name;
    this.weapon = null;
  }

  // ===== Работа с именем =====

  public String getName() {
    return name;
  }

  public void setName(String name) {
    validateName(name);
    this.name = name;
  }

  // ===== Работа с оружием =====

  public Weapon getWeapon() {
    return weapon;
  }

  public void setWeapon(Weapon weapon) {
    this.weapon = weapon;
  }

  public boolean hasWeapon() {
    return weapon != null;
  }

  // ===== Стрельба =====

  public void shootOnce() {
    if (weapon == null) {
      System.out.println(" не могу участвовать в перестрелке");
      return;
    }
    weapon.shoot();
    System.out.println();
  }

  public void shootSeveral(int times) {
    if (weapon == null) {
      System.out.println(" не могу участвовать в перестрелке");
      return;
    }

    for (int i = 0; i < times; i++) {
      weapon.shoot();
      System.out.println();
    }
  }

  public void shootSeconds(int seconds) {
    if (weapon == null) {
      System.out.println(" не могу участвовать в перестрелке");
      return;
    }

    if (weapon instanceof Automatic automatic) {
      automatic.shootSeconds(seconds);
    } else {
      System.out.println(name + ": текущее оружие не поддерживает стрельбу по секундам");
    }
  }

  @Override
  public String toString() {
    if (weapon == null) {
      return "Стрелок " + name + " без оружия";
    }
    if (weapon instanceof Pistol) {
      return "Стрелок " + name + " с пистолетом";
    }
    if (weapon instanceof Automatic) {
      return "Стрелок " + name + " с автоматом";
    }
    return "Стрелок " + name + " с оружием";
  }
}
