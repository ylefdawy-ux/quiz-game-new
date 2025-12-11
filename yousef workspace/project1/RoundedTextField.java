package project1;

import javax.swing.*;
import java.awt.*;


public class RoundedTextField extends JTextField {
    private int arc = 20; // corner round amount
    private Color borderColor = new Color(100, 100, 100); // border color
    private int strokeSize = 2; // border thickness

    public RoundedTextField() {
        this(0, 20);
    }

    public RoundedTextField(int columns) {
        this(columns, 20);
    }

    public RoundedTextField(int columns, int arc) {
        super(columns);
        this.arc = arc;
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    public void setArc(int arc) {
        this.arc = arc;
        repaint();
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
        repaint();
    }

    public void setStrokeSize(int size) {
        this.strokeSize = size;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2.setColor(getBackground()); // use background color
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc); // draw rounded box
        g2.dispose(); // free graphics
        super.paintComponent(g); // draw text and caret
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(borderColor); // set border color
        g2.setStroke(new BasicStroke(strokeSize)); // set border width
        int offset = strokeSize / 2; // center stroke
        g2.drawRoundRect(offset, offset, getWidth() - strokeSize, getHeight() - strokeSize, arc, arc); // draw border
        g2.dispose(); // free graphics
    }

    @Override
    public boolean contains(int x, int y) {
        Shape round = new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), arc, arc); // rounded shape
        return round.contains(x, y); // only accept clicks inside round area
    }
}
