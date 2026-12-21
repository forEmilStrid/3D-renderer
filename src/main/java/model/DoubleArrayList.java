package src.main.java.model;

import java.util.Arrays;

public class DoubleArrayList {
  private double[] arrayList = new double[2];
  private int index = 0;

  public void add(double d) {
    if (index >= arrayList.length) {
      arrayList = Arrays.copyOf(arrayList, arrayList.length * 2);
    }
    arrayList[index] = d;
    index++;
  }

  public void remove(int idx) {
    if (idx >= index || idx < 0) throw new IndexOutOfBoundsException();
    for (int i = idx + 1; i < index; i++) {
      arrayList[i - 1] = arrayList[i];
    }
    index--;
    if (arrayList.length > 2 && index <= arrayList.length / 4) {
      arrayList = Arrays.copyOf(arrayList, arrayList.length / 2);
    }
  }
}
