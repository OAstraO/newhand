package buttons;


import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
class MyRadio2 implements ItemListener
{
    //图标路径
    private String male ="D:\\dev\\java\\my\\icon\\my\\图标男压缩.jpg";
    private String female = "D:\\dev\\java\\my\\icon\\my\\图标女压缩.jpg";
    private JFrame frame = new JFrame("单选按钮事件");
    private Container cont = frame.getContentPane();
    private JRadioButton jradionmale = new JRadioButton("男");
    private JRadioButton jradiofemale = new JRadioButton("女");
    private JPanel pan = new JPanel();
    public MyRadio2()
    {
        //设置显示条
        pan.setBorder(BorderFactory.createTitledBorder("选择性别"));
        //设置排版
        pan.setLayout(new GridLayout(1, 3));
        //面板中加入两个单选按钮
        pan.add(this.jradionmale);
        pan.add(this.jradiofemale);
        //设置按钮组
        ButtonGroup group = new ButtonGroup();
        group.add(this.jradionmale);
        group.add(this.jradiofemale);
        //单选按钮设置监听器
        jradionmale.addItemListener(this);
        jradiofemale.addItemListener(this);
        //面板加入到框架的容器中
        cont.add(pan);
        this.frame.setSize(400, 200);
        this.frame.setVisible(true);
        //监听窗体关闭事件
        this.frame.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent obj)
            {
                System.exit(1);
            }
        });
    }
    public void itemStateChanged(ItemEvent e)
    {
        if (e.getSource() == jradionmale)
        {
            jradionmale.setIcon(new ImageIcon(male));
            jradiofemale.setIcon(null);
        } else
        {

            jradiofemale.setIcon(new ImageIcon(female));
            jradionmale.setIcon(null);
        }
    }
}
public class JRadioButtonDemo03
{
    public static void main(String args[])
    {
        new MyRadio2();
    }
}

