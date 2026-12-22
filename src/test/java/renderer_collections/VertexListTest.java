package renderer_collections;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    vertexList.setAsVertex(output, 0);
    assertArrayEquals(new double[] {1.0, 2.0, 3.0}, output);
  }

  @Test
  public void addingMultipleVertices() {
    vertexList.addVertex(1.0, 2.0, 3.0);
    vertexList.addVertex(9.0, 8.0, 7.0);
    vertexList.addVertex(12.0, 13.0, 14.0);
    double[] output = new double[3];
    vertexList.setAsVertex(output, 1);
    assertArrayEquals(new double[] {9.0, 8.0, 7.0}, output);
  }
}
