package tree;

import javax.swing.*;
import java.applet.*;//Applet 类中的四个方法给我们提供了一个框架，你可以在该框架上开发小程序：
// 一般运行在支持 Java 的 Web 浏览器内。因为它有完整的 Java API支持,所以Applet 是一个全功能的 Java 应用程序。
import java.awt.event.*;


import java.net.URL;
//定义tree5为雪(Snow)


public class tree5 extends JPanel implements ActionListener {

    JButton star = new JButton(); //Control the snow
    AudioClip clip = null;
    URL url = null;
    JLabel snowy;
    boolean play = true;
    private final int Width;

    public tree5(int layer) {
        /* Play the BGM*/
        url = this.getClass().getResource("/sources/music.wav");
        clip = Applet.newAudioClip(url);
        clip.loop();

        /* Calculate the relevant parameters and timer*/
        Width = (layer*4+3) * 17 + 150;

        /* Create the snow button*/
        URL imgUrl = this.getClass().getResource("/sources/Star.png");
        ImageIcon icon = new ImageIcon(imgUrl);  //Size: 50*50
        star.setIcon(icon);
        star.setBorder(null);
        star.setContentAreaFilled(false);
        star.setBounds(Width/2-40, 15, 50, 50);
        //star.setBounds(0, 0, 50, 50);
        star.addActionListener(this);
        this.add(star);
        this.snowy();
    }

    public void actionPerformed(ActionEvent e) {
        if (play) {
            snowy.setVisible(true);
        } else {
            snowy.setVisible(false);
        }

        play = !play;
    }

    private void snowy() { //Create the snow
        URL imgUrl = this.getClass().getResource("/sources/Snowy.gif");
        ImageIcon snow = new ImageIcon(imgUrl);
        snowy = new JLabel(snow);
        this.add(snowy);
        snowy.setVisible(false);
    }
}