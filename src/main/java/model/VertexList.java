package model;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;

public class VertexList {
  private DoubleArrayList vertexList;

  public void addVertex(double x, double y, double z) {
    vertexList.add(x);
    vertexList.add(y);
    vertexList.add(z);
  }

  public void removeVertex(int idx) {
    for (int i = 0; i <= 2; i++) {
      vertexList.removeDouble(idx * 3 + i);
    }
  } 

}
