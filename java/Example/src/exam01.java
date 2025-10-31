public class exam01 {
    public static int maxProduct(String[]words){
   //给你一个字符串数组 words，找出并返回 ength(words[i])* length(words[j])的最大值，并且这两个单词不含有公共字母。如果不存在这样的两个单词，返回0。//
    int len=words.length;
    int[]arr=new int[len];
    for(int i=0;i<len;i++){
       int length= words[i].length();
       for(int i=0;i<len;i++){
        for (int j=0;j<len;j++){
            arr[i]=1<<(words[i].charAt(j)-'a');
            }
        }
    }
    return res;
    }
    public int helper(String a){
        int ans=0;
        for(int i=0;i<a.length();i++){
            ans=1<<(a.charAt(i)-'a');
        }
        return  ans;
    }
}
