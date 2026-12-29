package model;

import renderer_collections.VertexList;

public class Object3D {

  private int[] vertices;
  private double dTheta = 0.0;
  private double theta = 0.0;
  private double[] center;

  public Object3D(int[] vertices) {
    this.vertices = vertices;

  }

  private double[] getCenter() {
    return new double[3];
    // TODO
  }

  public void setDTheta(double dTheta) {
    this.dTheta = dTheta;
  }

  public double getDTheta() {
    return dTheta;
  } 

  public void updateState() {
    theta += dTheta;
  }

}
