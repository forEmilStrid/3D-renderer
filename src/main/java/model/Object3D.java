package src.main.java.model;

public class Object3D {

  private double[][] vertices;
  private double dTheta = 0.0;

  public Object3D(double[][] vertices) {
    this.vertices = vertices;
  }

  public void setDTheta(double dTheta) {
    this.dTheta = dTheta;
  }

  public void move(double dx, double dy, double dz) {
    for (double[] v : vertices) {
      v[0] += dx;
      v[1] += dy;
      v[2] += dz;
    }
  }
}
