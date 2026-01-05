public class IncDecString {
    public static void main(String[]args){
        String s="aaaabbbbcccc";
        String result=sortString(s);
        System.out.println(result);
    }
    public static String sortString(String s){
        int[]freq=new int[26];
        for (char c : s.toCharArray()) {
            freq[c-'a']++;
        }
        StringBuilder sb=new StringBuilder();
        int remaining=s.length();
        while(remaining>0){
            for(int i=0;i<26;i++){
                if(freq[i]>0){
                sb.append((char)(i+'a'));
                freq[i]--;
                remaining--;
            }
        }
        
            for(int i=25;i>=0;i--){
                 if(freq[i]>0){
                sb.append((char)(i+'a'));
                freq[i]--;
                remaining--;
            }
            
        }
    }
        return sb.toString();
    }
}

