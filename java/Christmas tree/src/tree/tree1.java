package tree;
//导入java\awt包下所有的类，并不包括其子包下的类。
import java.awt.*;//java抽象窗口工具包,提供了许多用来设计GUI组件类,如Button(按钮)、TextField(文本框)和List(列表)等。
//导入java\awt\event包下的类。
import java.awt.event.*;//提供处理由 AWT 组件所激发的各类事件的接口和类。此包定义了事件和事件侦听器，以及事件侦听器适配器，它是让事件侦听器的编写过程更为轻松的便捷类。

import java.util.ArrayList; // 引入 ArrayList 类
import javax.swing.*;//导入swing这个包的所有类和接口

import  java.net.URL;//对于URL类的创建和使用,使用URL访问网络资源，获取url对象的相关信息。

//定义tree1为树高部分(Xmas)

//继承，用JFrame底层容器（窗口）
public class tree1 extends JFrame implements ActionListener{

//属性
    private int Width, Height;
    private boolean submit = false;
    //实例化对象
    JLayeredPane lp = new JLayeredPane();
    JLabel ct;
    JButton button;

    //JComboBox的用法
    String[]MyComboBox={};
    JComboBox<Integer>layerSelected = new JComboBox<>((ComboBoxModel) new tree3());
    tree2 p1, p2, p3, p4;

    //用前要引入
    ArrayList<Integer> colours = new ArrayList<Integer>();


    public tree1() {
        this.setTitle("狐狸子的圣诞树售卖店");
        URL iconUrl = this.getClass().getResource("/sources/tree.png");
        Image tree = Toolkit.getDefaultToolkit().getImage(iconUrl);
        this.setIconImage(tree);
        this.setLayout(null);
        this.setResizable(false);
        this.setSize(800, 650);
        this.setLocationRelativeTo(null); //Put the window to the centre of the screen
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        /*设置背景图片*/
        URL imgUrl = this.getClass().getResource("/sources/Background.jpg");
        ImageIcon background = new ImageIcon(imgUrl);
        JLabel bg = new JLabel(background);
        bg.setBounds(0, 0, background.getIconWidth(), background.getIconHeight());


        /*设置内容*/
        URL contentUrl = this.getClass().getResource("/sources/Content.png");
        ImageIcon content = new ImageIcon(contentUrl);
        ct = new JLabel(content);
        ct.setBounds(30, 50, content.getIconWidth(), content.getIconHeight());


        /*创建启动按钮*/
        button = new JButton("");
        URL url = this.getClass().getResource("/sources/Start.png");
        ImageIcon start = new ImageIcon(url);
        button.setIcon(start);
        button.setBorder(null);
        button.setContentAreaFilled(false);
        button.setBounds(150, 430, 200, 55);
        button.addActionListener((java.awt.event.ActionListener) this);

        lp.add(bg, new Integer(100));
        lp.add(ct, new Integer(150));
        lp.add(button, new Integer(200));
        this.setContentPane(lp);
    }



    public tree1(int layer, ArrayList<Integer>c) throws InterruptedException {

        this.setTitle("点击星星有惊喜呦╰(*°▽°*)╯");
        this.setLayout(null);
        this.setBackground(new Color(c.get(0), c.get(1), c.get(2)));
        Width = (layer*4+3) * 17 + 150;
        Height = (layer*4+2) *17 + 150;
        this.setSize(Width, Height);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        tree4 tree = new tree4(layer, c);
        this.setContentPane(tree);
        tree5 snow = new tree5(layer);
        this.setGlassPane(snow);
        snow.setOpaque(false);
        this.getGlassPane().setVisible(true);
        this.validate();
    }

    public void actionPerformed(ActionEvent arg0) {

        if (!submit) {
            /*Remove the landing page's component*/
            ct.setVisible(false);

            /*Change the content*/
            URL imgUrl = this.getClass().getResource("/sources/Data.png");
            ImageIcon customize = new ImageIcon(imgUrl);
            JLabel cm = new JLabel(customize);
            cm.setBounds(30, 50, customize.getIconWidth(), customize.getIconHeight());

            /*Change the button*/
            URL url = this.getClass().getResource("/sources/Submit.png");
            ImageIcon submit = new ImageIcon(url);
            button.setIcon(submit);
            button.setBorder(null);
            button.setContentAreaFilled(false);
            button.setBounds(75, 430, submit.getIconWidth(), submit.getIconHeight());
            button.addActionListener((java.awt.event.ActionListener) this);

            /*Make a combo box*/
            layerSelected.setBounds(215, 65, 75, 35);

            /*custom color*/
            p1 = new tree2(166, 27, 41); //Background colour
            p1.setBounds(270, 260, 300, 40);
            p1.setOpaque(false);
            p2 = new tree2(67, 178, 68); //Leafs colour
            p2.setBounds(310, 290, 220, 40);
            p2.setOpaque(false);
            p3 = new tree2(92, 55, 25); //Root colour
            p3.setBounds(310, 320, 220, 40);
            p3.setOpaque(false);
            p4 = new tree2(248, 223, 112); //Light colour
            p4.setBounds(310, 350, 220, 40);
            p4.setOpaque(false);

            lp.add(p1, new Integer(260));
            lp.add(p2, new Integer(262));
            lp.add(p3, new Integer(264));
            lp.add(p4, new Integer(268));
            lp.add(cm, new Integer(270));
            lp.add(layerSelected, new Integer(300));
        } else {
            colours.add(p1.getRedValue());
            colours.add(p1.getGreenValue());
            colours.add(p1.getBlueValue());
            colours.add(p2.getRedValue());
            colours.add(p2.getGreenValue());
            colours.add(p2.getBlueValue());
            colours.add(p3.getRedValue());
            colours.add(p3.getGreenValue());
            colours.add(p3.getBlueValue());
            colours.add(p4.getRedValue());
            colours.add(p4.getGreenValue());
            colours.add(p4.getBlueValue());

            this.dispose();
            int height = (int)layerSelected.getSelectedItem();
            tree1 c = null;
            try {
                c = new tree1(height, colours);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            c.setVisible(true);
        }
        submit = !submit;
    }
}
