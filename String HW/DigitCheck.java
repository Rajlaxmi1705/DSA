 
 class DigitCheck{
    public static void main(String[]args){
        String s="a12bc3";
        boolean ans=digitContains(s);
        System.out.println(ans);


    }
    public static boolean digitContains(String s){
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (ch>= '0'&& ch<= '9') {
                return true;
            }
    

            }
            return false;
        }
        
    }
 