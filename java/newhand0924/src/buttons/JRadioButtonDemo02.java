package buttons;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
//完成单选的实现
class MyRadio1
{
    //设置一窗体
    private JFrame frame = new JFrame("单选按钮");
    //获取窗体容器
    private Container cont = frame.getContentPane();
    //定义三个窗体按钮
    private JRadioButton jradio1 = new JRadioButton("男");
    private JRadioButton jradio2 = new JRadioButton("女");
    //定义一个面板
    private JPanel pan = new JPanel();
    public MyRadio1()
    {
        //设置边框显示条
        pan.setBorder(BorderFactory.createTitledBorder("性别："));
        //定义排版样式
        pan.setLayout(new GridLayout(3, 1));
        //定义按钮组
        ButtonGroup group=new ButtonGroup();
        //把单选按钮添加到按钮组中，这样只能选组中的一个按钮，真正实现单选
        group.add(jradio1);
        group.add(jradio2);
        pan.add(this.jradio1);
        pan.add(this.jradio2);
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
}
public class JRadioButtonDemo02
{
    public static void main(String args[])
    {
        new MyRadio1();
    }
}
