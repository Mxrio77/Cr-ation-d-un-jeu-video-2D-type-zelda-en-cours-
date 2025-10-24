package main;

import java.awt.Color;
import java.awt.Dimension;


import javax.swing.JPanel;

public class Panel extends JPanel implements Runnable {


        public final int tileSize = 80;
        public final int windowWidth = tileSize * 10;
        public final int windowHeight = tileSize * 10;

      

       public Panel() {
        this.setPreferredSize(new Dimension(windowWidth, windowHeight));
        this.setBackground(new Color(101, 126, 153));
        

        
        }




       @Override
       public void run() {
        
       }
}
