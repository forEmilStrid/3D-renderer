package renderer_collections;

import java.util.Arrays;

public class VertexList {
  private double[] vertexList = new double[3];
  private int currIndex = 0;

  public void addVertex(double x, double y, double z) {
    if (currIndex + 3 >= vertexList.length) {
      vertexList = Arrays.copyOf(vertexList, vertexList.length * 2);
    }
    vertexList[currIndex] = x;
    vertexList[currIndex + 1] = y;
    vertexList[currIndex + 2] = z;
    currIndex += 3;
  }

  public void removeVertex(int idx) {
    //TODO
  } 

  public void setAsVertex(double[] vertexOutput, int idx) {
    int realIndex = idx * 3;
    if (realIndex < vertexList.length) {
      vertexOutput[0] = vertexList[realIndex];
      vertexOutput[1] = vertexList[realIndex + 1];
      vertexOutput[2] = vertexList[realIndex + 2];
    }
  }

  @Override
  public boolean equals(Object obj) {
    double[] otherList = (double[]) obj;

    if (otherList.length == vertexList.length) {
      for (int i = 0; i < vertexList.length; i++) {
        if (otherList[i] != vertexList[i]) return false;
      }
      return true;
    }
    return false;
  }
}
