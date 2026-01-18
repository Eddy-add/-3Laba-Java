package ru.kobzhasarov.util;

public final class MathUtil {

  private MathUtil() {
  }

  public static double pow(String x, String y) {
    int a = Integer.parseInt(x);
    int b = Integer.parseInt(y);
    return Math.pow(a, b);
  }
}
