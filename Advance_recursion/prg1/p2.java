import java.util.ArrayList;

class Demo{
    public static void main(String[]args){
    int n=4;
    ArrayList<String>al=new ArrayList<>();
    generateParantheses(n,"",0,0,al);
    System.out.println(al);

}
public static void generateParantheses(int n,String str,int open, int close,ArrayList<String>al){
if(str.length()==n*2){
    al.add(str);
    return;
}
if(open<n){
    generateParantheses(n, str+"(", open+1, close, al);
}
if (close<open) {
    generateParantheses(n, str+")", open, close+1, al);
    
            }
    }
}