package model;

import renderer_collections.VertexList;

public class Object3D {

  private int[] vertices;
  private double dTheta = 0.0;

  public Object3D(int[] vertices) {
    this.vertices = vertices;
  }

  public void setDTheta(double dTheta) {
    this.dTheta = dTheta;
  }

  public double getDTheta() {
    return dTheta;
  } 

}
