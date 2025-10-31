public class zb_find {
    public int Binary_Search(int a[],int k){
        int low,high,mid,flag=0;
        low=1;
        high=a.length;
        while(low<=high){
            mid=(low+high)/2;
            if(k<a[mid])
            low=mid+1;
            else{
                flag=mid;
                System.out.println(flag);
                break;
            }
        }return  flag;
    }
    public static void main(String[]args){
        int[]b={11,99,2,44,56,23,124,25,88};
        zb_find c1=new zb_find();
        c1.Binary_Search(b,124);

    }
}
