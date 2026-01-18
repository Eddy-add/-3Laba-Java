package ru.kobzhasarov.building;

public class House {

  private int floors;

  public House(int floors) {
    setFloors(floors);
  }

  public int getFloors() {
    return floors;
  }

  public void setFloors(int floors) {
    if (floors <= 0) {
      throw new IllegalArgumentException("Количество этажей должно быть больше 0");
    }
    this.floors = floors;
  }

  @Override
  public String toString() {
    return "Дом с " + floors + " " + floorsWord(floors);
  }

  private static String floorsWord(int floors) {
    int mod100 = floors % 100;
    if (mod100 >= 11 && mod100 <= 14) {
      return "этажами";
    }

    return (floors % 10 == 1) ? "этажом" : "этажами";
  }
}
