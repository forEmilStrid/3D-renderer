package renderer_collections;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.BeforeEach;


public class VertexListTest {

  VertexList vertexList; 

  @BeforeEach
  public void preTests() {
    vertexList = new VertexList();
  }

  @Test
  public void addingVertex() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    double[] output = new double[3];
    assertArrayEquals(new double[] {1.0, 2.0, 3.0}, vertexList.getAsVertex(output, 0));
  }

  @Test
  public void addingVertexNegativeIndex() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    double[] output = new double[3];
    assertThrows(IndexOutOfBoundsException.class, () -> vertexList.getAsVertex(output, -1));
  }

  @Test
  public void addingVertexExceedingIndex() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    double[] output = new double[3];
    assertThrows(IndexOutOfBoundsException.class, () -> vertexList.getAsVertex(output, 1));
  }

  @Test
  public void addingMultipleVertices() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    vertexList.addVertex(9.0, 8.0, 7.0);
    vertexList.addVertex(12.0, 13.0, 14.0);
    double[] output = new double[3];
    assertArrayEquals(new double[] {1.0, 2.0, 3.0}, vertexList.getAsVertex(output, 0));
    assertArrayEquals(new double[] {9.0, 8.0, 7.0}, vertexList.getAsVertex(output, 1));
    assertArrayEquals(new double[] {12.0, 13.0, 14.0}, vertexList.getAsVertex(output, 2));
  }


  @Test
  public void removingVertex() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    vertexList.addVertex(9.0, 8.0, 7.0);
    double[] output = new double[3];;
    assertArrayEquals(new double[] {1.0, 2.0, 3.0}, vertexList.removeVertex(output, 0));
    assertArrayEquals(new double[] {9.0, 8.0, 7.0}, vertexList.getAsVertex(output, 0));
  }

  @Test
  public void removingMultipleVertices() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    vertexList.addVertex(9.0, 8.0, 7.0);
    vertexList.addVertex(12.0, 13.0, 14.0);
    double[] output = new double[3];
    assertArrayEquals(new double[] {1.0, 2.0, 3.0}, vertexList.removeVertex(output, 0));
    assertArrayEquals(new double[] {9.0, 8.0, 7.0}, vertexList.getAsVertex(output, 0));
    assertArrayEquals(new double[] {9.0, 8.0, 7.0}, vertexList.removeVertex(output, 0));
    assertArrayEquals(new double[] {12.0, 13.0, 14.0}, vertexList.getAsVertex(output, 0));
    assertArrayEquals(new double[] {12.0, 13.0, 14.0}, vertexList.removeVertex(output, 0));
  }


}
