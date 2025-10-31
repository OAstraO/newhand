import  javax.swing.JOptionPane;
public class c
{
    public static void main(String args[])
    {
        String s;
        double	length,width,girth,area;
        s = JOptionPane.showInputDialog("输入矩形的长：");
        length = Double.parseDouble(s);
        s = JOptionPane.showInputDialog("输入矩形的宽：");
        width = Double.parseDouble(s);
        girth = (length + width) * 2;
        area = length * width;
        JOptionPane.showMessageDialog(null,"周长为：" + girth + "\n" + "面积为：" + area);
    }
}
//GUI