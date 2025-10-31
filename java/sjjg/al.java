import java.util.ArrayList;

public class al {
    public static void main(String[] args) {
        ArrayList list=new ArrayList();
        list.add(new animals("cat"));
        list.add(new animals("dog"));
        list.add(new animals("rabbit"));
        for (int i=0;i< list.size();i++){
            animals a=(animals)list.get(i);
            a.show();
        }
    }
}

class animals{
    private String kind;
    public animals(String kind) {
        this.kind = kind;
    }
    public void show(){
        System.out.println(kind);
    }
}
