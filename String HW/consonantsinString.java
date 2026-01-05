class Consonant{
    public static void main(String[]args){
       String str="abcdef";
       int count=consonantCount(str);
       System.out.println(count); 
    }
    public static int consonantCount(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
        
        if (ch>='a'&& ch<='z'&&
        !(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')) {

            count++;
            
        }
        
            
        }
        return count;
    }
   
}