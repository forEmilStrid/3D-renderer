package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.lang.Math;


public class RendererPanel extends JPanel {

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

  double[][] vertices = {
    {0.5, 0.5, 0.5}, {-0.5, 0.5, 0.5},
    {0.5, -0.5, 0.5}, {0.5, 0.5, -0.5},
    {-0.5, -0.5, 0.5}, {-0.5, 0.5, -0.5},
    {0.5, -0.5, -0.5}, {-0.5, -0.5, -0.5}
  };
  int[][] faces = {
    {0, 1, 4, 2}, {3, 5, 7, 6}, {0, 1, 5, 3}, 
    {2, 4, 7, 6}, {0, 2, 6, 3}, {1, 4, 7, 5}};

  Timer timer = new Timer(1000/60, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent arg0) {
      objectTheta += dObjectTheta;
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
    imageGraphics.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
    imageGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    imageGraphics.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
    imageGraphics.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
    imageGraphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    imageGraphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
    imageGraphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    imageGraphics.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
    
    scale = Math.min(renderImage.getWidth() / 2.0, renderImage.getHeight() / 2.0);
    cx = renderImage.getWidth() / 2.0;
    cy = renderImage.getHeight() / 2.0;


    addMouseListener(new MouseAdapter() {
      Point2D lastPos = null;
      @Override
      public void mousePressed(MouseEvent e) {
        
        Point2D currPoint = e.getPoint();

        if (lastPos != null) {
          
        }
      }
    });

    addKeyListener(new KeyListener() {

      @Override
      public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
          case KeyEvent.VK_A:
            cameraOffset[0] += 0.1;
            break;
          case KeyEvent.VK_D:
            cameraOffset[0] -= 0.1;
            break;
          default:
            break;
        }
      }

      @Override
      public void keyReleased(KeyEvent e) {
        
      }

      @Override
      public void keyTyped(KeyEvent e) {
        
      }
      
    });
  }


  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    imageGraphics.setColor(backGroundColor);
    imageGraphics.fillRect(0, 0, renderImage.getWidth(), renderImage.getHeight());
    imageGraphics.setColor(lineColor);
    System.out.println(cameraOffset[0]);
    for (int[] f : faces) {

      for (int i = 0; i < f.length; i++) {

        double[] beginVertex = vertices[f[i]];
        double[] endVertex = vertices[f[(i+1) % f.length]];

        drawLine(toScreen(project(translate(rotateY(beginVertex, objectTheta), cameraOffset[0], cameraOffset[1], cameraOffset[2]))), toScreen(project(translate(rotateY(endVertex, objectTheta), cameraOffset[0], cameraOffset[1], cameraOffset[2]))));
        
        drawLine(toScreen(project(translate(translate(rotateY(beginVertex, objectTheta), 2.5, -1.0, 2.0), cameraOffset[0], cameraOffset[1], cameraOffset[2]))), 
                 toScreen(project(translate(translate(rotateY(endVertex, objectTheta), 2.5, -1.0, 2.0), cameraOffset[0], cameraOffset[1], cameraOffset[2]))));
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
    int x1 = (int) Math.round(v1[0]);
    int y1 = (int) Math.round(v1[1]);
    int x2 = (int) Math.round(v2[0]);
    int y2 = (int) Math.round(v2[1]);
    imageGraphics.drawLine(x1, y1, x2, y2);
  }

  double[] rotateY(double[] v, double objectTheta) {
    return new double[] {
      Math.cos(objectTheta) * v[0] + Math.sin(objectTheta) * v[2],
      v[1],
      Math.cos(objectTheta) * v[2] - Math.sin(objectTheta) * v[0]
    };
  }


  /* TODO
  double[] rotateX(double[] v, double objectTheta) {
    return new double[] {

    };
  }
  */

  double[] translate(double[] v, double dx, double dy, double dz) {
    return new double[] {
      v[0] + dx,
      v[1] + dy,
      v[2] + dz
    };
  }

  double[] cross(double[] v1, double[] v2) {
    return new double[] {
      v1[1] * v2[2] - v1[2] * v2[1],
      v1[2] * v2[0] - v1[0] * v2[2],
      v1[0] * v2[1] - v1[1] * v2[0]
    };
  }
}
