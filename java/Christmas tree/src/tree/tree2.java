package tree;
import javax.swing.*;//导入swing这个包的所有类和接口

import java.awt.*;//导入java\awt包下所有的类如Button(按钮)、TextField(文本框)和List(列表)等，并不包括其子包下的类。
import java.awt.event.*;//导入java\awt\event包下的类。
import javafx.application.Application;
//定义tree2为颜色部分（RGB）

//JPanel 是一种中间层容器，它能容纳组件并将组件组合在一起，但它本身必须添加到其他容器中使用。
//JPanel的默认布局方式为FlowLayout（流式布局）

//ActionListener动作事件监听器，当你在点击按钮时希望可以实现一个操作就得用到该接口了。
public class tree2 extends JPanel implements ActionListener {
    //创建属性

    //对于基础类型来说，用final修饰后其值不可以改变。
    //对于引用类型来说，用final修饰后其引用的对象不可改变，但可以改变对象的内容。
    final int[] defaultColor = new int[3];
    int[] rgb = new int[3];
    //JLabel组件表示的是一个标签，本身是用于显示信息的，一般情况下是不能直接更改器显示内容的。
    // 创建完的Label对象可以通过Container类中的add()方法，加入到容器中，
     JLabel label = new JLabel("        ");//根据格式创建一个标签，括号内为标签文本
    //原final JLabel label = new JLabel("        ");

    //创建按钮
    JButton cc = new JButton("选择颜色");

    //RadioButton(单选按钮)，单选按钮就是在给定的多个选择项中选择一个，并且只能选择一个。
    JRadioButton customize = new JRadioButton("默认色", false);

    public tree2(int r, int g, int b) {

        //Java图形化界面设计——布局管理器之FlowLayout（流式布局）
        //组件按照加入的先后顺序按照设置的对齐方式从左向右排列，一行排满到下一行开始继续排列
        //构造一个新的 FlowLayout，它是默认居中对齐的，默认的水平和垂直间隙是5个像素
        FlowLayout f = (FlowLayout)this.getLayout();
        //设置组件之间以及组件与 Container 的边之间的水平间隙。
        f.setHgap(15);

        /*保存默认颜色的 RGB 值*/
        defaultColor[0] = r;
        defaultColor[1] = g;
        defaultColor[2] = b;

        /*将颜色设置为默认颜色*/
        rgb[0] = defaultColor[0];
        rgb[1] = defaultColor[1];
        rgb[2] = defaultColor[2];

        /*制作颜色选择器按钮*/
        //将监听器交给按钮
        cc.addActionListener(this);
        //按钮大小
        cc.setSize(70, 35);

        /*制作色块*/
        //JLabel要setOpaque为true才能看到背景
        label.setOpaque(true);
        //看见的背景大小
        label.setSize(35, 35);
        label.setBackground(new Color(r, g, b));

        /*将 JRadioButton 设为默认颜色*/
        //setSize() 是一个函数，通常用于设置组件（如窗口、面板、文本框等）的尺寸大小。
        // 使用 setSize() 函数可以设置组件的大小，但不会改变组件在容器中的位置。
        customize.setSize(30, 35);

        //setOpaque（）该组件绘制其边界内的所有像素
        customize.setOpaque(true);

        //无边框线条填充
        customize.setBorder(null);

        //关于Java设置按钮透明的方法暂时发现了两种，分别是setOpaque和setContentAreaFilled。
        customize.setContentAreaFilled(false);

        //原来这里必须有事件监听对象，并且this指本身这个对象，这个类会实现监听器这个接口。
        customize.addActionListener(this);

        this.add(label);
        this.add(cc);
        this.add(customize);

    }

//这是接口ActionListener里面定义的一个抽象方法，所有实现这个接口的类都要重写这个方法。
//一般情况下，这是在编写GUI程序时，组件发生“有意义”的事件时会调用这个方法，
// 比如按钮被按下，文本框内输入回车时都会触发这个事件，然后调用你编写的事件处理程序。
//编写一个ActionListener类的侦听器，组件注册该侦听器，侦听器内部要编写这个actionPerformed方法。
    public void actionPerformed(ActionEvent e) {

        //e是指一个事件，如ActionEvent，MouseMoveEvent等，它有一个事件发起者，用e.getSource()可以获得，
        // 但getSource()返回的是Object类型（保持方法的通用性）
        // 如果已经知道是按钮产生的事件，可以用（JButton）e.getSourse（）强制转换成JButton对象，这样就可以用JButton对象的方法了。
        if (e.getSource() == customize) {
//isEnable：是否启用部件的键盘和鼠标事件
//isSelected：判断某个元素是否被选中
//setEnabled 和setClickable
            cc.setEnabled(!customize.isSelected());
            rgb[0] = defaultColor[0];
            rgb[1] = defaultColor[1];
            rgb[2] = defaultColor[2];
            label.setBackground(new Color(rgb[0], rgb[1], rgb[2]));
        }

        if (e.getSource() == cc && (!customize.isSelected())) {
            Color color = JColorChooser.showDialog(this, "选取颜色", null);
          /* isEnable：是否启用部件的键盘和鼠标事件isEnable：是否启用部件的键盘和鼠标事件isEnable：
          是isEnable：是否启用部件的键盘和鼠标事件
          isSelected：判断某个元素是否被选中
           // setEnabled 和setClickable参考：*/
            if (color == null) {
                return;
            }
            label.setBackground(color);

            rgb[0] = color.getRed();
            rgb[1] = color.getGreen();
            rgb[2] = color.getBlue();
        }
    }

    public int getRedValue() {
        return rgb[0];
    }

    public int getGreenValue() {
        return rgb[1];
    }

    public int getBlueValue() {
        return rgb[2];
    }

}
