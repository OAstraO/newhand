public class lb {
    public static void main(String[] args) {
        LinkNode node1=new LinkNode();
        node1.setData(100);
        LinkNode node2=new LinkNode();
        node2.setData(200);
//        设置node1的下一个结点为node2
        node1.setNext(node2);
//        假设node2引用其他新的结点
        node2=new LinkNode();
        System.out.println(node2.getData());
//        假设目前只有node1的引用
        System.out.println(node1.getNext().getData());
//        单链表上第三个节点
        node1.getNext().setNext(new LinkNode());
        node1.getNext().getNext().setData(260);
        System.out.println( node1.getNext().getNext().getData());


    }

}
class LinkNode{
    private int data=-1;
    private LinkNode next=null;
//    public LinkNode(int data ){
//        this.data=data;
//    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public LinkNode getNext() {
        return next;
    }

    public void setNext(LinkNode next) {
        this.next = next;
    }
}