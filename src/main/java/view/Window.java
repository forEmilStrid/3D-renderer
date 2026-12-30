package view;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.WindowConstants;


public class Window {

  public static void main(String[] args) {
    EventQueue.invokeLater(new Runnable() {
      @Override
      public void run() {
        new Window(700, 700);
      }
    });
  }

  public Window(int width, int height) {
    JFrame frame = new JFrame();
    JPanel panel = new JPanel(new BorderLayout());


    JPanel renderPanel = new RendererPanel(width, height);
    VertexEditor vertexEditor = new VertexEditor();


    frame.setContentPane(panel);
    //panel.add(vertexEditor);
    panel.add(renderPanel);

    frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

  }
}

