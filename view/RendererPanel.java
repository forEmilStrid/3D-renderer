package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.lang.Math;


public class RendererPanel extends JPanel {

  private static final double dotRadius = 3.0;
  private static final double cameraDistance = 1.5;
  private static final double dTheta = Math.PI / 1000.0;

  double cx;
  double cy;

  BufferedImage renderImage;
  Graphics2D imageGraphics;
  double[][] vertices = {
    {0.5, 0.5, 0.5}, {-0.5, 0.5, 0.5},
    {0.5, -0.5, 0.5}, {0.5, 0.5, -0.5},
    {-0.5, -0.5, 0.5}, {-0.5, 0.5, -0.5},
    {0.5, -0.5, -0.5}, {-0.5, -0.5, -0.5}
  };
  int[][] faces = {{0, 1, 4, 2}, {3, 5, 7, 6}};
  double scale;

  Timer timer = new Timer(1000/60, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent arg0) {
      for (double[] v : vertices) {

        double newX = Math.cos(dTheta) * v[0] + Math.sin(dTheta) * v[2];
        double newY = Math.cos(dTheta) * v[2] - Math.sin(dTheta) * v[0];

        v[0] = newX;
        v[2] = newY;
      }
      repaint();
    }
  });

  public RendererPanel(int width, int height) {
    renderImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    timer.start();

    setFocusable(true);
    setBackground(Color.BLACK);
    setPreferredSize(new Dimension(renderImage.getWidth(), renderImage.getHeight()));

    imageGraphics = renderImage.createGraphics();
    
    scale = Math.min(renderImage.getWidth() / 2.0, renderImage.getHeight() / 2.0);
    cx = renderImage.getWidth() / 2.0;
    cy = renderImage.getHeight() / 2.0;
  }


  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    imageGraphics.setColor(Color.WHITE);
    imageGraphics.fillRect(0, 0, renderImage.getWidth(), renderImage.getHeight());
    imageGraphics.setColor(Color.BLACK);

    for (int[] f : faces) {
      System.out.println("new face");

      for (int i = 0; i < f.length; i++) {

        double[] beginVertex = vertices[f[i]];
        double[] endVertex = vertices[f[(i+1) % f.length]];

        drawLine(toScreen(project(beginVertex)), toScreen(project(endVertex)));
      }
    }

    g.drawImage(renderImage, 0, 0, this);
  }

  double[] project(double[] v) {
    double camZ = v[2] + cameraDistance;
    return new double[] {
      v[0] / camZ,
      v[1] / camZ
    };
  }

  double[] toScreen(double[] v) {
    return new double[] {
      cx + v[0] * scale,
      cx + v[1] * scale
    };
  }

  void drawLine(double[] v1, double[] v2) {
    imageGraphics.drawLine((int) v1[0], (int) v1[1], (int) v2[0], (int) v2[1]);
  }


}
