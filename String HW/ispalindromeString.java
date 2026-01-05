public class ispalindromeString {
    public static void main(String[]args){
        String s="abcdcba";
        String ch=" ";
        for(int i=s.length()-1;i>=0;i--){
            ch+=s.charAt(i);

        }
        if(s.equals(ch)){
            System.out.println("is palindrome");
        }else{
            System.out.println("is not palindrome");
        }
    }
    
}
