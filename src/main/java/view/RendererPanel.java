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
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.Timer;

import model.Object3D;
import model.RendererCanvas;

import java.lang.Math;
import java.util.ArrayList;


public class RendererPanel extends JPanel {


  private static final int FPS = 60;

  double cx;
  double cy;

  BufferedImage renderImage;
  Graphics2D imageGraphics;
  double scale;

  double[][] startingVertices = {
    {0.5, 0.5, 0.5}, {-0.5, 0.5, 0.5},
    {0.5, -0.5, 0.5}, {0.5, 0.5, -0.5},
    {-0.5, -0.5, 0.5}, {-0.5, 0.5, -0.5},
    {0.5, -0.5, -0.5}, {-0.5, -0.5, -0.5}
  };
  int[][] startingFaces = {
    {0, 1, 4, 2}, {3, 5, 7, 6}, {0, 1, 5, 3}, 
    {2, 4, 7, 6}, {0, 2, 6, 3}, {1, 4, 7, 5}};

  RendererCanvas canvas;
  ArrayList<Object3D> objects = new ArrayList<>();
  
  Timer timer = new Timer(1000/FPS, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent arg0) {
      /* 
      for (Object3D obj : objects) {
        obj.updateState();
      }
      */
      canvas.rotateObjects();
      repaint();
    }
  });

  public RendererPanel(int width, int height) {
    setFocusable(true);
    setBackground(Color.BLACK);
    setPreferredSize(new Dimension(width, height));

    canvas = new RendererCanvas(width, height);
    canvas.addVertices(startingVertices);
    canvas.addFaces(startingFaces);

    timer.start();
  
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
            canvas.translateCameraX(0.1);
            break;
          case KeyEvent.VK_D:
            canvas.translateCameraX(-0.1);
            break;
          case KeyEvent.VK_W:
            canvas.translateCameraZ(-0.1);
            break;
          case KeyEvent.VK_S:
            canvas.translateCameraZ(0.1);
            break;
          case KeyEvent.VK_SPACE:
            canvas.translateCameraY(0.1);
            break;
          case KeyEvent.VK_SHIFT:
            canvas.translateCameraY(-0.1);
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
    canvas.updateRendererImage();
    g.drawImage(canvas.getCanvasImage(), 0, 0, this);
  }
}
