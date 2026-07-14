package com.mycompany.javagraphics;
 import java.awt.*;
import java.awt.event.*;
public class AWT_FirstProgram extends Frame {
   
    public AWT_FirstProgram()
    {
       setTitle("My First AWT Program");
        setSize(500,500);
        setVisible(true);

        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                dispose();
                System.exit(0);
            }
        });
        
    }
    public void paint(Graphics g){
        int w = getWidth();
        int h = getHeight();

        g.drawLine(w / 2, 0, w / 2, h); // Vertical split
        g.drawLine(0, h / 2, w, h / 2); // Horizontal split

        g.drawOval(w/4 - 50, h/4 - 50, 100, 100);
        
        g.drawRect(w-(w/4) - 50, h/4 - 50, 100, 100);

        int[] xPoints = {w/4, w/4 - 50, w/4 + 50};
        int[] yPoints = {h - (h / 4) - 50, h - (h / 4) + 50, h - (h / 4) + 50};
        g.drawPolygon(xPoints, yPoints, 3);

        int[] xDiamond = {w-(w/4), w-(w/4) - 50, w-(w/4), w-(w/4) + 50};
        int[] yDiamond = {h - (h / 4) - 50, h - (h / 4),h - (h / 4) + 50,h - (h / 4)};
        g.drawPolygon(xDiamond, yDiamond, 4);
    }

    public static void main(String args[])
    {
        new AWT_FirstProgram();
    }
}
