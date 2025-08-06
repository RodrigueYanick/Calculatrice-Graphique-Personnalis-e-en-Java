package outils;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JTextField;

public class MyTextField extends JTextField {

    private int radius;
    public MyTextField(int radius, String texte){
        super(texte);
        this.radius = radius;
        this.setOpaque(false);
        this.setBorder(null);
        }
    protected void paintComponent(Graphics g){
        Graphics2D g2 = (Graphics2D)g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        super.paintComponent(g);
        g2.dispose();
    }
    protected void paintBorder(Graphics g){
        Graphics2D g2 = (Graphics2D)g.create();
        g2.setColor(Color.decode("#f4f4f4"));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, radius, radius);
        g2.dispose();
    }

}
