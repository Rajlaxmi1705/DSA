class Demo{
public static void main(String[]args){
    String str="abc";
    generateSubsequences(str,0," ");

}
static void generateSubsequences(String str,int ind,String sb){
   generateSubsequences(str, ind+1, sb+str.charAt(ind));
   generateSubsequences(str, ind+1, sb);


}
}