class Palindrome{
    public static void main(String[]args){
        String s="abcdcba";
        boolean result=isPalindrome(s);
        System.out.println(result);
    }
    public static boolean isPalindrome(String s){
        int n=s.length();
        for (int i = 0; i < n/2; i++) {
            if(s.charAt(i)!=s.charAt(n-1-i)){
                return false;

            }
            
        }
        return true;
    }
}