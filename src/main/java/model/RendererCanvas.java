package model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import renderer_collections.VertexList;


public class RendererCanvas {

  private static final double dotRadius = 3.0;
  private static final double cameraDistance = 3.0;
  private static final double dObjectTheta = Math.PI / 100.0;
  private static final Color backGroundColor = Color.BLACK;
  private static final Color lineColor = Color.GREEN;

  double cx;
  double cy;

  double objectTheta = 0.0;
  double[] cameraOffset = {0.0, 0.0, 0.0};
  double camTheta = 0.0;

  BufferedImage renderImage;
  Graphics2D imageGraphics;
  double scale;

  private VertexList vertices = new VertexList();
  private List<int[]> faces = new ArrayList<>(); 

  public RendererCanvas(int width, int height) {
    renderImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    scale = Math.min(width / 2.0, height / 2.0);
    cx = width / 2.0;
    cy = height / 2.0;
  }

  public void addVertex(double x, double y, double z) {
    vertices.addVertex(x, y, z);
  }

  public void addFace(int[] face) {
    faces.add(face);
  }

  public void updateRendererImage() {

    imageGraphics.setColor(backGroundColor);
    imageGraphics.fillRect(0, 0, renderImage.getWidth(), renderImage.getHeight());
    imageGraphics.setColor(lineColor);

    for (int[] f : faces) {

      for (int i = 0; i < f.length; i++) {
        /*
        double[] beginVertex = vertices.getVertex(f[i]);
        double[] endVertex = vertices.getVertex(f[(i+1) % f.length]);

        drawLine(toScreen(project(translate(rotateY(beginVertex, objectTheta), cameraOffset[0], cameraOffset[1], cameraOffset[2]))), toScreen(project(translate(rotateY(endVertex, objectTheta), cameraOffset[0], cameraOffset[1], cameraOffset[2]))));
        
        drawLine(toScreen(project(translate(translate(rotateY(beginVertex, objectTheta), 2.5, -1.0, 2.0), cameraOffset[0], cameraOffset[1], cameraOffset[2]))), 
                 toScreen(project(translate(translate(rotateY(endVertex, objectTheta), 2.5, -1.0, 2.0), cameraOffset[0], cameraOffset[1], cameraOffset[2]))));
        */
      }
    }
  }


}
