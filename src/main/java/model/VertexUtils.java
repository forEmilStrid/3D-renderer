package model;

public class VertexUtils {

  public static double[] translate(double[] v, double dx, double dy, double dz) {
    v[0] += dx;
    v[1] += dy;
    v[2] += dz;
    return v;
  }

  public static double[] hover(double[] v, double Theta) {
    v[1] += Math.sin(Theta); 
    return v;
  }

  public static double[] rotateY(double[] v, double Theta) {
    double newX = Math.cos(Theta) * v[0] + Math.sin(Theta) * v[2];
    v[2] = Math.cos(Theta) * v[2] - Math.sin(Theta) * v[0];
    v[0] = newX;
    return v;
  }

  public static double[] cross(double[] v1, double[] v2) {
    return new double[] {
      v1[1] * v2[2] - v1[2] * v2[1],
      v1[2] * v2[0] - v1[0] * v2[2],
      v1[0] * v2[1] - v1[1] * v2[0]
    };
  }

  public static double[] project(double[] projectOn, double[] v, double[] cameraPos) {
    double camZ = v[2] + cameraPos[2];
    projectOn[0] = (v[0] + cameraPos[0]) / camZ;
    projectOn[1] = (v[1] + cameraPos[1]) / camZ;
    return projectOn;
  }

  public static double[] toScreen(double[] v, double cx, double cy, double scale) {
    v[0] = cx + v[0] * scale;
    v[1] = cy + v[1] * scale;
    return v;
  }
}
