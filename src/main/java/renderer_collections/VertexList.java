package renderer_collections;

import java.util.Arrays;

public class VertexList {
  private double[] vertexList = new double[3];
  private double[] currVertex;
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
    if (idx < 0) throw new IndexOutOfBoundsException();
    int realIndex = idx * 3;
    if (realIndex + 2 >= currIndex) throw new IndexOutOfBoundsException();
    if (currIndex > realIndex + 3) {
      for (int i = realIndex + 3; i < currIndex; i++) {
        vertexList[i - 3] = vertexList[i];
      }
    }
    currIndex -= 3;
    if (vertexList.length > 6 && currIndex <= vertexList.length / 3) {
      vertexList = Arrays.copyOf(vertexList, vertexList.length / 3);
    }
  } 

  public double[] removeVertex(double[] vertexOutput, int idx) {
    if (idx < 0) throw new IndexOutOfBoundsException();
    int realIndex = idx * 3;
    if (realIndex + 2 >= currIndex) throw new IndexOutOfBoundsException();
    if (currIndex > realIndex + 3) {
      int ctr = 0;
      for (int i = realIndex + 3; i < currIndex; i++) {
        if (ctr < 3) {
          vertexOutput[ctr] = vertexList[i - 3];
          ctr++;
        }
        vertexList[i - 3] = vertexList[i];
      }
    }
    currIndex -= 3;
    if (vertexList.length > 6 && currIndex <= vertexList.length / 3) {
      vertexList = Arrays.copyOf(vertexList, vertexList.length / 3);
    }
    return vertexOutput;
  } 


  public double[] getAsVertex(double[] vertexOutput, int idx) {
    if (idx < 0) throw new IndexOutOfBoundsException();
    int realIndex = idx * 3;
    if (realIndex + 2 >= currIndex) throw new IndexOutOfBoundsException();
    if (realIndex < vertexList.length) {
      vertexOutput[0] = vertexList[realIndex];
      vertexOutput[1] = vertexList[realIndex + 1];
      vertexOutput[2] = vertexList[realIndex + 2];
    }
    return vertexOutput;
  }

  double[] getVertices() {
    return vertexList;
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
