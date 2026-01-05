class ReverseWordInsentence{
    public static void main(String[]args){

     String str="the sky is blue";
     String ans=reverseWords(str);
     System.out.println(ans);
    }
    public static String reverseWords(String str){
        StringBuilder result=new StringBuilder();
     String[]words=str.split(" ");
        StringBuilder sb=new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            sb.append(words[i]);
            if(i!=0){
                sb.append(" ");

            }

        }
     return sb.toString();
    }
}


