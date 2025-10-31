public class lb1 {
    public static void main(String[] args) {
        LinkNode1 node =new LinkNode1();
        node.data=100;
        node.next=new LinkNode1(125,new LinkNode1());
        LinkNode1 head=node;
        head.next.next.data=299;
//通历操作:
        LinkNode1 p=head;
        System.out.println("遍历单链表，打印每个结点中的数据元素信息");
        while (p!=null)
        {System.out.println(p.data);//执行访问p结点的机关作
            p=p.next;//改为引用当前结点的下一个结点
        }
    }
}
class LinkNode1 {
    int data = -1;
    LinkNode1 next = null;//地址城,LinkNode引用类型public LinkNode(int data,LinkNode next){this.data = data;this.next = next;

    public LinkNode1(int data,LinkNode1 next){
    this.data=data;
    this.next=next;
}
    public LinkNode1(){

}
}