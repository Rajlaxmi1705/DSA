import java.util.HashMap;

class CheckIsomorphic{
    public static void main(String[]args){
        String s1="abc";
        String s2="xxz";
         boolean ans= IsotrophicString(s1,s2);
         System.out.println(ans);

    }
    public static boolean IsotrophicString(String s1,String s2){
        HashMap<Character,Character>hm=new HashMap<>();
        for (int i=0;i<s1.length();i++) {
            char ch=s1.charAt(i);
            char chh=s2.charAt(i);
            if(hm.containsKey(ch)){
                if(hm.get(ch)!=chh){
                    return false;
                }
            }else{
                hm.put(ch,chh);
            }
            
        }
        
        return true;

    }
}