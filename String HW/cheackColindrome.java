class Colindrome{
    public static void main (String[]args){
        String str="abcdcba";
        boolean ans=Iscolindrome(str);
        System.out.println(ans);


    }
    public static boolean Iscolindrome(String str){
        int mismatchcount=0;
        for(int i=0;i<str.length()-3;i++){
            if(str.charAt(i)!=str.charAt(i+2)){
               mismatchcount++;
            }
            if(mismatchcount>1){
                     return false;
            }
        }
        return true;

    }
} 