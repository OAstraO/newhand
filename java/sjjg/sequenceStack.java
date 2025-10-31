public class sequenceStack<T> {
    final int MaxSize=10;
    private T[] stackArray;
    private int top;
    public sequenceStack( )
    {
        top=-1;
        stackArray=(T[])new Object[MaxSize];
    }

    public sequenceStack(int n)
    {
        if (n<=0) {
            System .out.println("数组...程序运行！");
            System.exit(1);
        }
        top=-1;
        stackArray=(T[])new Object[n];
    }

    public void push(T obj)
    {
        if(top==stackArray.length-1){
            T []p=(T[])new Object [top*2];
            for(int i=0;i<=top;i++)
                p[i]=stackArray[i];
            stackArray=p;
        }
        top++;
        stackArray[top]=obj;
    }

    public T pop()
    {
        if(top==-1){
            System.out.println("空栈，无法删除元素");
            return null;
        }
        top--;
        return stackArray[top+1];
    }

    public T getHead()
    {
        if(top==-1){
            System.out.println("空栈，无法删除元素");
            return null;
        }
        return stackArray[top];
    }

    public boolean isEmpty()
    {
        return top==-1;
    }
    public int size()
    {
        return top+1;
    }
    public void nextOrder()
    {
        for(int i=top;i>=0;i--)
            System.out.println(stackArray[i]);
    }
    public void clear()
    {
        top=-1;
    }
    public static void main(String[] args) {
        sequenceStack<String> ss=new sequenceStack<String>();
        ss.push("a");
        ss.push("b");
        ss.push("c");
        ss.push("w");

        System.out.println(ss.pop());
        System.out.println(ss.pop());
        System.out.println(ss.pop());
        System.out.println(ss.pop());
        System.out.println(ss.pop());
    }
}
