//数组的增删改查

//1.1在尾部增加
//1.检查数组是否已满：在添加新元素之前，检查当前的 size 是否达到了数组的容量。
// 如果是，通常需要扩容数组（创建一个新的、更大的数组并将现有元素复制过去）。
//2.将元素添加到数组中：直接将新元素放置在 size 当前表示的下标位置。
//3.更新逻辑大小 size：增加 size 以反映当前数组中的元素数量。
public class array_demo{
    //定义私有成员变量
    private int[]array;//存储整型数组
    private int size;//存储元素个数
    private int capacity;//数组最大容量
    //定义有参构造函数，初始化数组和大小
    public array_demo(int capacity){
        this.capacity=capacity;
        this.array=new int[capacity];
        this.size=0;
    }
    //添加元素到数组尾部
    public void add(int element){
        //如果数组满了就扩容
        if(size>=capacity){
            increaseCapacity();
        }
        //没满直接添加
        array[size]=element;
        size++;
    }
    //扩容方法
    public void increaseCapacity(){
        //新容量为当前的两倍
        int newCapacity=capacity*2;
        //新数组存新容器
        int[]newArray=new int[newCapacity];
        //把旧数组中的元素复制到新数组
        for(int i=0;i<size;i++){
            newArray[i]=array[i];
        }
        // 更新引用，指向新的数组
        array = newArray;
        capacity = newCapacity; // 更新容量
    }
    //打印数组当前状态
    public void printArray(){
        for(int i=0;i<size;i++){
            System.out.println(array[i]+"");
        }
        System.out.println();
    }
}





//1.2在中间增加

//1.3超范围增加
//2.1删
