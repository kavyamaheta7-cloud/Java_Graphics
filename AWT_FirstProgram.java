package com.mycompany.javagraphics;
 import java.awt.*;
import java.awt.event.*;
public class AWT_FirstProgram extends Frame {
   
    public AWT_FirstProgram()
    {
       setTitle("My First AWT Program");
        setSize(500,400);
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
        g.drawLine(w/2,0,w/2,h);
        g.drawLine(0,h/2,w,h/2);
        
        int Qwidth = w/2;
        int Qheight = h/2;
        //int margin = 2;
        g.drawRect((Qwidth/2)/2,(Qheight/2)/2,(Qwidth/2),(Qheight/2));
        g.drawOval((Qwidth/2)/2,650,(Qwidth/2),(Qheight/2));
//g.drawRect(50,50,100,100);
    }

    public static void main(String args[])
    {
        new AWT_FirstProgram();
    }
}