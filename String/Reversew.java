public class Reversew {
    public static void main(String[]args){
        String str="the sky is blue";
        String result=reverseW(str);
        System.out.println(result);
    }
    public static String reverseW(String str){
        String[]words=str.trim().split("\\s");
        StringBuilder sb=new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            sb.append(words[i]);
             if(i>0){
            sb.append(" ");

        }

        }
        return sb.toString();
            
        }
    }
    
