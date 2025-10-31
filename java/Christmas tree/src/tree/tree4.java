package tree;
/*import的两种导入声明
单类型导入(single-type-import) （例:import java.util.ArrayList; ）；
按需类型导入(type-import-on-demand) （例:import java.util.*;）。*/
import javax.swing.*;
import java.util.*;
import java.util.ArrayList;
import java.util.Timer;

import java.awt.*;
import java.awt.event.*;
//多线程
import java.lang.Thread ;
import java.lang.Runnable;

//定义tree4为树(Tree)

public class tree4 extends JPanel implements ActionListener{
//定义属性
    private int x;
    private int y;
    private int[] range;
    private int endY;
    private final int layer;
    private boolean change = false;
    Timer time;
    private ArrayList<Integer> colours = new ArrayList<Integer>();


    public tree4(int layer, ArrayList<Integer> cs) throws InterruptedException {
        this.layer = layer;
        this.colours.addAll(cs);
        this.setLayout(null);
        range = new int[layer *8];
        time = new Timer();

        time.wait();
    }

    public void paintComponent(Graphics g) {
        //super.paint(g);
        this.drawLeafs(g);
        this.drawRoot(g);
        if (change) {
            this.drawBalls(g, 0);
        } else {
            this.drawBalls(g, 1);
        }
    }

    public void actionPerformed(ActionEvent e) {
        this.repaint();
        change = !change;
    }

    private void drawLeafs(Graphics g) {
        x = 50;
        y = 50;
        int maxLeafs = layer*4 + 3;
        int leaf = 1;
        int pos = maxLeafs/2 + 1;
        int index = 0;

        for (int i = 0; i < layer; i++) {
            for (int j = 0; j < 4; j++) {
                x = x + 17 * pos; //Find the start position
                range[index] = x; //Record the start position of this line
                index++;

                for (int k = 0; k < leaf; k++) {
                    g.setColor(new Color(colours.get(3), colours.get(4), colours.get(5))); //Draw the leafs
                    g.fillRect(x, y, 15, 15);
                    g.setColor(new Color(colours.get(0), colours.get(1), colours.get(2))); //Fill the space
                    g.fillRect(x+15, y, 2, 15);
                    g.fillRect(x, y+15, 17, 2);
                    x += 17;
                }

                range[index] = x; //Record the end position of this line
                index++;
                leaf += 2; //The number of leafs will increase by 2 for each line
                pos --;
                x = 50;
                y += 17;
            }
            leaf -= 4;
            pos += 2;
        }
        endY = y;
    }

    private void drawRoot(Graphics g) {
        x = 50;
        y = endY;

        for (int i = 0; i < 3; i++) {
            x = x + 17*(layer + 2);
            g.setColor(new Color(colours.get(6), colours.get(7), colours.get(8)));
            for (int j = 0; j < (2*layer+1); j++) {
                g.fillRect(x, y, 15, 15);
                x += 17;
            }

            x = 50;
            y += 17;
        }
    }

    private void drawBalls(Graphics g, int init) { //Set the first ball's colour
        Color[] colors = {new Color(0, 0, 0, 0), new Color(colours.get(9), colours.get(10), colours.get(11))};
        int lights = 3;
        int winding = 15;
        for (int i = 0; i < layer-2; i++) {
            /* Calculate the corresponding x range*/
            int line = i*4 + 6;
            int xStart = range[line * 2];
            int xEnd = range[line*2 + 1];
            int range = (xEnd - xStart) / lights;
            int xpos = xStart + 10;
            int ypos = 50 + line * 17;

            /*Start to draw the lights*/
            for (int j = 0; j < lights/2 + 1; j++) {
                g.setColor(colors[init % 2]);
                g.fillOval(xpos, ypos, 23, 23);
                init++;
                xpos += range;
                ypos += winding;
            }
            ypos -= 2*winding;
            for (int j = lights/2 + 1; j < lights; j++) {
                g.setColor(colors[init % 2]);
                g.fillOval(xpos, ypos, 23, 23);
                init++;
                xpos += range;
                ypos -= winding;
            }
            lights+=2;
            winding--;
        }
    }
}