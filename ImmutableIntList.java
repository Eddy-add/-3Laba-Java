package ru.kobzhasarov.collections;

import java.util.Arrays;

public class ImmutableIntList {

  private final int[] values;


  // 2) Инициализация перечислением (через запятую)
  public ImmutableIntList(int... values) {
    if (values == null) {
      throw new IllegalArgumentException("values is null");
    }
    this.values = Arrays.copyOf(values, values.length);
  }

  // 3) Инициализация другим списком (копирование значений)
  public ImmutableIntList(ImmutableIntList other) {
    if (other == null) {
      throw new IllegalArgumentException("other is null");
    }
    this.values = other.toArray();
  }

  public int size() {
    return values.length;
  }

  public boolean isEmpty() {
    return values.length == 0;
  }

  public int get(int index) {
    checkIndex(index);
    return values[index];
  }

  // Замена значения в позиции.
  // Чтобы список оставался "неизменяемым", возвращаем НОВЫЙ объект.
  public ImmutableIntList set(int index, int newValue) {
    checkIndex(index);
    int[] copy = Arrays.copyOf(values, values.length);
    copy[index] = newValue;
    return new ImmutableIntList(copy);
  }

  // Все значения как стандартный массив (копия, чтобы снаружи не меняли внутренности)
  public int[] toArray() {
    return Arrays.copyOf(values, values.length);
  }

  @Override
  public String toString() {
    return Arrays.toString(values);
  }

  private void checkIndex(int index) {
    if (index < 0 || index >= values.length) {
      throw new IndexOutOfBoundsException(
          "index=" + index + ", size=" + values.length);
    }
  }
}
