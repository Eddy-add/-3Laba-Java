package ru.kobzhasarov.main;


import java.util.Scanner;
import ru.kobzhasarov.building.House;
import ru.kobzhasarov.collections.ImmutableIntList;
import ru.kobzhasarov.geometry.Point;
import ru.kobzhasarov.person.Shooter;
import ru.kobzhasarov.util.MathUtil;
import ru.kobzhasarov.weapon.Automatic;
import ru.kobzhasarov.weapon.Pistol;

public class Main {

  public static void main(String[] args) {
    if (args.length >= 2) {
      runPowFromArgs(args[0], args[1]);
    }

    Scanner scanner = new Scanner(System.in);

    while (true) {
      printMenu();
      int choice = readInt(scanner, "Выбор: ");

      switch (choice) {
        case 1 -> demoHouse(scanner);
        case 2 -> demoPistol(scanner);
        case 3 -> demoImmutableList(scanner);
        case 4 -> demoAutomatic(scanner);
        case 5 -> demoShooter(scanner);
        case 6 -> demoPointEquals(scanner);
        case 0 -> {
          System.out.println("Выход.");
          return;
        }
        default -> System.out.println("Нет такого пункта.");
      }

      System.out.println();
    }
  }

  private static String readString(Scanner scanner, String prompt) {
    System.out.print(prompt);
    return scanner.nextLine();
  }

  private static String readValidName(Scanner scanner) {
    while (true) {
      String name = readString(scanner, "Введите имя стрелка: ");

      if (name.isBlank()) {
        System.out.println("Имя не может быть пустым.");
        continue;
      }

      if (!name.matches("[А-Яа-яA-Za-z ]+")) {
        System.out.println("Имя должно содержать только буквы.");
        continue;
      }

      return name;
    }
  }


  private static void printMenu() {
    System.out.println("=== Лабораторная 3 (вариант 6) ===");
    System.out.println("1) Дом (этажи > 0)");
    System.out.println("2) Пистолет (перезарядка / разрядка)");
    System.out.println("3) Неизменяемый список int");
    System.out.println("4) Автомат (скорострельность, стрелять N секунд)");
    System.out.println("5) Стрелок (с оружием / без оружия)");
    System.out.println("6) equals для Point");
    System.out.println("0) Выход");
  }

  private static void runPowFromArgs(String x, String y) {
    try {
      double result = MathUtil.pow(x, y);
      System.out.println("pow(" + x + ", " + y + ") = " + result);
      System.out.println();
    } catch (NumberFormatException e) {
      System.out.println("Аргументы для pow должны быть целыми числами.");
      System.out.println();
    }
  }

  private static void demoHouse(Scanner scanner) {
    System.out.println("=== Дом ===");
    int floors = readInt(scanner, "Введите количество этажей (> 0): ");

    try {
      House house = new House(floors);
      System.out.println("Создан: " + house);
    } catch (IllegalArgumentException e) {
      System.out.println("Ошибка: " + e.getMessage());
    }
  }


  private static void demoPistol(Scanner scanner) {
    System.out.println("=== Пистолет ===");

    int capacity = readInt(scanner, "Введите ёмкость магазина: ");
    Pistol pistol;

    try {
      pistol = new Pistol(capacity);
    } catch (IllegalArgumentException e) {
      System.out.println("Ошибка: " + e.getMessage());
      return;
    }

    while (true) {
      System.out.println();
      System.out.println("Текущее состояние: "
          + pistol.getBullets() + "/" + pistol.getMaxBullets()
          + " | заряжен: " + (pistol.isLoaded() ? "да" : "нет"));

      System.out.println("1) Зарядить патроны");
      System.out.println("2) Выстрелить N раз");
      System.out.println("3) Разрядить пистолет");
      System.out.println("0) Назад");

      int choice = readInt(scanner, "Выбор: ");

      switch (choice) {
        case 1 -> {
          int toLoad = readInt(scanner, "Сколько патронов зарядить: ");
          try {
            int extra = pistol.reloadMagazine(toLoad);
            if (extra > 0) {
              System.out.println("Лишние патроны возвращены: " + extra);
            }
          } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
          }
        }

        case 2 -> {
          int shots = readInt(scanner, "Сколько раз выстрелить: ");
          for (int i = 0; i < shots; i++) {
            pistol.shoot();
          }
          System.out.println();
        }

        case 3 -> {
          int removed = pistol.unloadMagazine();
          System.out.println("Извлечено патронов: " + removed);
        }

        case 0 -> {
          return;
        }

        default -> System.out.println("Нет такого пункта.");
      }
    }
  }


  private static void demoImmutableList(Scanner scanner) {
    System.out.println("=== Неизменяемый список значений ===");

    // 1) Инициализация перечислением
    ImmutableIntList byValues = new ImmutableIntList(1, 2, 3);
    System.out.println("Создание перечислением: " + byValues);

    // 2) Инициализация массивом
    int size = readInt(scanner, "Размер списка для создания массивом: ");
    if (size < 0) {
      System.out.println("Размер не может быть отрицательным.");
      return;
    }

    int[] values = new int[size];
    for (int i = 0; i < size; i++) {
      values[i] = readInt(scanner, "values[" + i + "] = ");
    }

    ImmutableIntList list = new ImmutableIntList(values);
    System.out.println("Создание массивом: " + list);

    // 3) Инициализация другим списком (копирование)
    ImmutableIntList copied = new ImmutableIntList(list);
    System.out.println("Создание копированием: " + copied);

    // size + isEmpty
    System.out.println("Размер: " + list.size());
    System.out.println("Пустой? " + (list.isEmpty() ? "да" : "нет"));

    // get
    if (!list.isEmpty()) {
      int index = readInt(scanner, "Введите индекс для get (0.." + (list.size() - 1) + "): ");
      try {
        System.out.println("get(" + index + ") = " + list.get(index));
      } catch (IndexOutOfBoundsException e) {
        System.out.println("Ошибка: " + e.getMessage());
      }
    }

    // set
    if (!list.isEmpty()) {
      int index = readInt(scanner, "Введите индекс для замены (0.." + (list.size() - 1) + "): ");
      int newValue = readInt(scanner, "Введите новое значение: ");

      try {
        ImmutableIntList changed = list.set(index, newValue);
        System.out.println("Новый объект после set: " + changed);
        System.out.println("Старый объект остался прежним: " + list);
        System.out.println("Проверка: list.get(" + index + ") = " + list.get(index));
        System.out.println("Проверка: changed.get(" + index + ") = " + changed.get(index));
      } catch (IndexOutOfBoundsException e) {
        System.out.println("Ошибка: " + e.getMessage());
      }
    }

    // toArray
    int[] arrayCopy = list.toArray();
    System.out.println("toArray(): " + java.util.Arrays.toString(arrayCopy));
  }


  private static void demoAutomatic(Scanner scanner) {
    System.out.println("=== Автомат ===");
    System.out.println("1) Конструктор без параметров");
    System.out.println("2) Конструктор с ёмкостью");
    System.out.println("3) Конструктор с ёмкостью и скорострельностью");

    int mode = readInt(scanner, "Выбор: ");

    Automatic automatic;
    try {
      automatic =
          switch (mode) {
            case 1 -> new Automatic();
            case 2 -> new Automatic(readInt(scanner, "Ёмкость: "));
            case 3 -> new Automatic(
                readInt(scanner, "Ёмкость: "),
                readInt(scanner, "Скорострельность: "));
            default -> {
              System.out.println("Нет такого варианта.");
              yield null;
            }
          };
    } catch (IllegalArgumentException e) {
      System.out.println("Ошибка: " + e.getMessage());
      return;
    }

    if (automatic == null) {
      return;
    }

    System.out.println("Автомат: " + automatic);
    int load = readInt(scanner, "Сколько зарядить: ");
    automatic.reloadMagazine(load);

    int seconds = readInt(scanner, "Сколько секунд стрелять: ");
    automatic.shootSeconds(seconds);
  }

  private static void demoShooter(Scanner scanner) {
    System.out.println("=== Стрелок ===");

    String name = readValidName(scanner);
    Shooter shooter = new Shooter(name);

    try {
      shooter = new Shooter(name);
    } catch (IllegalArgumentException e) {
      System.out.println("Ошибка: " + e.getMessage());
      return;
    }

    while (true) {
      System.out.println();
      System.out.println("Текущее состояние:");
      System.out.println(shooter);

      System.out.println("1) Изменить имя");
      System.out.println("2) Убрать оружие");
      System.out.println("3) Взять пистолет");
      System.out.println("4) Взять автомат");
      System.out.println("5) Выстрелить 1 раз");
      System.out.println("6) Выстрелить N раз");
      System.out.println("7) Стрелять по секундам (только автомат)");
      System.out.println("0) Назад");

      int choice = readInt(scanner, "Выбор: ");

      switch (choice) {
        case 1 -> {
          String newName = readString(scanner, "Новое имя: ");
          try {
            shooter.setName(newName);
          } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
          }
        }

        case 2 -> shooter.setWeapon(null);

        case 3 -> {
          int cap = readInt(scanner, "Ёмкость магазина пистолета: ");
          try {
            shooter.setWeapon(new Pistol(cap));
          } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
          }
        }

        case 4 -> {
          int cap = readInt(scanner, "Ёмкость магазина автомата: ");
          int rate = readInt(scanner, "Скорострельность: ");
          try {
            shooter.setWeapon(new Automatic(cap, rate));
          } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
          }
        }

        case 5 -> shooter.shootOnce();

        case 6 -> {
          int times = readInt(scanner, "Сколько раз выстрелить: ");
          shooter.shootSeveral(times);
        }

        case 7 -> {
          int seconds = readInt(scanner, "Сколько секунд стрелять: ");
          shooter.shootSeconds(seconds);
        }

        case 0 -> {
          return;
        }

        default -> System.out.println("Нет такого пункта.");
      }
    }
  }


  private static void demoPointEquals(Scanner scanner) {
    System.out.println("=== Сравнение точек ===");

    int x1 = readInt(scanner, "Введите x первой точки: ");
    int y1 = readInt(scanner, "Введите y первой точки: ");

    int x2 = readInt(scanner, "Введите x второй точки: ");
    int y2 = readInt(scanner, "Введите y второй точки: ");

    Point p1 = new Point(x1, y1);
    Point p2 = new Point(x2, y2);

    System.out.println("Первая точка: " + p1);
    System.out.println("Вторая точка: " + p2);

    if (p1.equals(p2)) {
      System.out.println("Точки РАВНЫ (координаты совпадают)");
    } else {
      System.out.println("Точки НЕ равны");
    }
  }


  private static int readInt(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String s = scanner.nextLine().trim();
      try {
        return Integer.parseInt(s);
      } catch (NumberFormatException e) {
        System.out.println("Ошибка: введите целое число.");
      }
    }
  }
}
