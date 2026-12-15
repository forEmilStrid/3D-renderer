package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.lang.Math;

import model.Vector3D;

public class RendererPanel extends JPanel {

  private static final double dotRadius = 3.0;
  private static final double cameraDistance = 1.5;
  private static final double focalLength = 100.0;
  private static final double dTheta = Math.PI / 1000.0;

  private double theta = 0.0;

  BufferedImage renderImage;
  Graphics2D imageGraphics;
  List<Vector3D> vertices;
  List<int[]> faces;

  Timer timer = new Timer(1000/60, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent arg0) {
      for (Vector3D v : vertices) {
        double prevVx = v.x;
        v.x = Math.cos(dTheta) * v.x + Math.sin(dTheta) * v.z;
        v.z = Math.cos(dTheta) * v.z - Math.sin(dTheta) * prevVx;
      }
      repaint();
      System.out.println("Frame update! theta = " + theta);
    }
  });

  public RendererPanel(int width, int height) {
    renderImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    timer.start();

    setFocusable(true);
    setBackground(Color.BLACK);
    setPreferredSize(new Dimension(renderImage.getWidth(), renderImage.getHeight()));

    imageGraphics = renderImage.createGraphics();
    
    vertices = new ArrayList<>();
    faces = new ArrayList<>();

    Vector3D v1 = new Vector3D(0.5, 0.5, 0.5);
    Vector3D v2 = new Vector3D(-0.5, 0.5, 0.5);
    Vector3D v3 = new Vector3D(0.5, -0.5, 0.5);
    Vector3D v4 = new Vector3D(0.5, 0.5, -0.5);
    Vector3D v5 = new Vector3D(-0.5, -0.5, 0.5);
    Vector3D v6 = new Vector3D(-0.5, 0.5, -0.5);
    Vector3D v7 = new Vector3D(0.5, -0.5, -0.5);
    Vector3D v8 = new Vector3D(-0.5, -0.5, -0.5);

    vertices.add(v1);
    vertices.add(v2);
    vertices.add(v3);
    vertices.add(v4);
    vertices.add(v5);
    vertices.add(v6);
    vertices.add(v7);
    vertices.add(v8);

  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    imageGraphics.setColor(Color.WHITE);
    imageGraphics.fillRect(0, 0, renderImage.getWidth(), renderImage.getHeight());

    double cx = renderImage.getWidth() / 2.0;
    double cy = renderImage.getHeight() / 2.0;

    imageGraphics.setColor(Color.BLACK);
    for (Vector3D v : vertices) {
      double z = v.z + cameraDistance;


      double scale = renderImage.getWidth() / 2.0;
      double canvasX = cx + (v.x / z) * scale;
      double canvasY = cy + (v.y / z) * scale;
      imageGraphics.draw(new Ellipse2D.Double(canvasX - dotRadius, canvasY - dotRadius, dotRadius * 2, dotRadius * 2));


    }

    g.drawImage(renderImage, 0, 0, this);
  }
}
