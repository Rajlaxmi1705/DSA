import java.util.HashMap;
import java.util.HashSet;

class reverseCharacter{
    public static void main(String[] args) {
        String s1="computer";
        String s2="cat";
       HashSet<Character>set=new HashSet<>();
       for(int i=0;i<s2.length();i++){
        set.add(s2.charAt(i));
       }
       StringBuilder sb=new StringBuilder();
       for(int i=0;i<s1.length();i++){
        if (!set.contains(s1.charAt(i))) {
            
        
        sb.append(s1.charAt(i));
       }
       
    }
    System.out.println( sb.toString());
}


}