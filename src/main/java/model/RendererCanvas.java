package model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import renderer_collections.VertexList;


public class RendererCanvas {

  private static final Color backGroundColor = Color.BLACK;
  private static final Color lineColor = Color.GREEN;

  double cx;
  double cy;

  double objectsTheta = 0.0;
  double objectsdTheta = 0.05;
  double[] cameraPos = {0.0, 0.0, 3.0};
  double camTheta = 0.0;

  BufferedImage renderImage;
  Graphics2D imageGraphics;
  double scale;

  double[] beginVertex = new double[3];
  double[] endVertex = new double[3];
  double[] projBeginVertex = new double[2];
  double[] projEndVertex = new double[2];

  private VertexList vertices = new VertexList();
  private List<int[]> faces = new ArrayList<>(); 

  public RendererCanvas(int width, int height) {
    renderImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    imageGraphics = renderImage.createGraphics();
    imageGraphics.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
    imageGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    imageGraphics.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
    imageGraphics.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
    imageGraphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    imageGraphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
    imageGraphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    imageGraphics.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

    scale = Math.min(width / 2.0, height / 2.0);
    cx = width / 2.0;
    cy = height / 2.0;
  }

  public void addVertex(double x, double y, double z) {
    vertices.addVertex(x, y, z);
  }

  public void addVertices(double[][] vertices) {
    for (double[] v : vertices) {
      addVertex(v[0], v[1], v[2]);
    }
  }

  public void addFaces(int[][] faces) {
    for (int[] f : faces) {
      this.faces.add(f);
    }
  }

  public void addFace(int[] face) {
    faces.add(face);
  }

  public BufferedImage getCanvasImage() {
    return renderImage;
  } 

  public void updateRendererImage() {

    imageGraphics.setColor(backGroundColor);
    imageGraphics.fillRect(0, 0, renderImage.getWidth(), renderImage.getHeight());
    imageGraphics.setColor(lineColor);

    for (int[] f : faces) {

      for (int i = 0; i < f.length; i++) {
        vertices.getAsVertex(beginVertex, f[i]);
        vertices.getAsVertex(endVertex, f[(i+1) % f.length]);

        VertexUtils.rotateY(beginVertex, objectsTheta);
        VertexUtils.rotateY(endVertex, objectsTheta);

        VertexUtils.hover(beginVertex, objectsTheta);
        VertexUtils.hover(endVertex, objectsTheta);

        VertexUtils.project(projBeginVertex, beginVertex, cameraPos);
        VertexUtils.project(projEndVertex, endVertex, cameraPos);

        VertexUtils.toScreen(projBeginVertex, cx, cy, scale);
        VertexUtils.toScreen(projEndVertex, cx, cy, scale);

        drawLine(projBeginVertex, projEndVertex);
      
      }
    }
  }

  private void drawLine(double[] v1, double[] v2) {
    int x1 = (int) Math.round(v1[0]);
    int y1 = (int) Math.round(v1[1]);
    int x2 = (int) Math.round(v2[0]);
    int y2 = (int) Math.round(v2[1]);
    imageGraphics.drawLine(x1, y1, x2, y2);
  }

  public void translateCameraX(double d) {
    cameraPos[0] += d;
  }

  public void translateCameraY(double d) {
    cameraPos[1] += d;
  }

  public void translateCameraZ(double d) {
    cameraPos[2] += d;
  }

  public void rotateObjects() {
    objectsTheta += objectsdTheta;
  }


}
