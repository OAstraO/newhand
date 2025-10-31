package snake;

import javax.swing.*;

public class GameWin extends JFrame {
    public void launch(){
        //设置窗口是否可见
        this.setVisible(true);
        //设置窗口的大小
        this.setSize(600,600);
        //设置窗口位置在屏幕居中
        this.setLocationRelativeTo(null);
        //设置窗口标题
        this.setTitle("test——snake");
    }
    public static void main(String[] args) {
        GameWin gameWin=new GameWin();
        gameWin.launch();

    }
}


