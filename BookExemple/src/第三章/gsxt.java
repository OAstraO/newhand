package 第三章;
import java.time.LocalTime;
import java.util.Scanner;
/*图书类（Book）：
a) 图书编号（id）
b) 图书名称（name）
c) 图书单价（price）
d) 库存数量（storage）*/
class Book {
    //将属性私有化
    private int bno;
    private String bid;
    private String name;
    private double price;
    private int stocks;
//构造方法
    public Book(int bno, String bid, String name, double price, int stocks) {
        this.bno = bno;
        this.bid = bid;
        this.name = name;
        this.price = price;
        this.stocks = stocks;
    }

    public int getBno() {
        return bno;
    }

    public String getBid() {
        return bid;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStocks() {
        return stocks;
    }
}

/*订单项类（OrderItem）：
a) 图书（book）
b) 购买数量（num）*/
class OrderItem {
    private Book book;
    private int nums;

    public OrderItem(Book book, int nums) {
        this.book = book;
        this.nums = nums;
    }

    public Book getBook() {
        return book;
    }

    public int getNums() {
        return nums;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setNums(int nums) {
        this.nums = nums;
    }
}
class Order {
    private String oid;
    private OrderItem[] items;
    private double total;

    public Order(String oid) {
        this.oid = oid;
        this.items = new OrderItem[3];
    }

/*订单类（Order）：
a) 订单号（orderID）
b) 订单总额（total）
c) 订单项列表（items）*/
    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public OrderItem[] getItems() {
        return items;
    }

    public void setItems(OrderItem item, int idx) {
        this.items[idx] = item;
    }

    public double getTotal() {
        calcTotal();
        return total;
    }

    private void calcTotal() {
        double total = 0;
        for (int i = 0; i < items.length; ++i) {
            total += items[i].getNums() * items[i].getBook().getPrice();
        }
        this.total = total;
    }


    public void setTotal(double total) {
        this.total = total;
    }
}

//定义测试类
public class gsxt {

    public static void main(String[] args) {
        Book[] books = new Book[3];  // 存储图书

        outBookInfo(books);
        // 购买图书
        Order order = purchase(books);
        // 打印订单
        outOrderInfo(order);
    }

    private static void outOrderInfo(Order order) {
        System.out.println("-------------------\t图书订单\t--------------------");
        System.out.println("订单编号：" + order.getOid());
        System.out.println("\t图书名称\t\t购买数量\t图书单价");
        OrderItem[] items = order.getItems();
        String line = null;
        for (int i = 0; i < items.length; ++i) {
            line = items[i].getBook().getName() + "\t" + items[i].getNums() + "\t" + items[i].getBook().getPrice();
            System.out.println(line);
        }
        System.out.println("订单总额：￥" + order.getTotal());
        System.out.println("------------------------------------------------");
    }

    private static Order purchase(Book[] books) {
        Scanner sc = new Scanner(System.in);
        OrderItem item = null;
//购买图书时，需要选择图书的数量，所以需要在订单项类里定义获取图书对象以及图书数量的方法。
        Order order = new Order("book-order-" + LocalTime.now().toString());
        for (int i = 0; i < books.length; i++) {
            System.out.print("请选择需要购买的图书编号：");
            int bno = sc.nextInt();
            System.out.print("购买数量：");
            int num = sc.nextInt();
            item = new OrderItem(books[bno - 1], num);
            order.setItems(item, i);
            System.out.println("请继续购买图书。");
        }
        sc.close();
        return order;

    }
//指定订单项以及获取订单的订单列表、订单号、订单总额等信息，所以需要有订单列表、订单号、订单总额指定订单项等方法。
    private static void outBookInfo(Book[] books) {
        books[0] = new Book(1, "b978-7-115-548", "Java基础案例编程", 19.9, 100);
        books[1] = new Book(2, "b328-3-124-431", "Python数据分析", 29.9, 56);
        books[2] = new Book(3, "b112-8-765-904", "机器学习实战（上）", 39.9, 220);

        System.out.println("-------------------\t图书列表\t--------------------");
        System.out.println("编号\t\tISBN\t\t\t名称\t\t\t价格\t\t库存");
        String line = null;
        for (int i = 0; i < books.length; i++) {
            line = books[i].getBno() + "\t" + books[i].getBid() + "\t" + books[i].getName() + "\t" + books[i].getPrice()
                    + "\t" + books[i].getStocks();
            System.out.println(line);
        }
        System.out.println("------------------------------------------------");
    }
}
