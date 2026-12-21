package src.main.java.model;

import java.util.Arrays;

public class IntArrayList {
  private int[] arrayList = new int[2];
  private int index = 0;

  public void add(int integer) {
    if (index >= arrayList.length) {
      arrayList = Arrays.copyOf(arrayList, arrayList.length * 2);
    }
    arrayList[index] = integer;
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
