package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class RendererPanel extends JPanel{

  BufferedImage renderImage;
  Graphics2D imageGraphics;

  public RendererPanel(int width, int height) {
    renderImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

    setFocusable(true);
    setBackground(Color.BLACK);
    setPreferredSize(new Dimension(renderImage.getWidth(), renderImage.getHeight()));

    imageGraphics = renderImage.createGraphics();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.drawImage(renderImage, 0, 0, this);
  }
}
