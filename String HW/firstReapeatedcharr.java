import java.util.HashSet;

public class firstReapeatedcharr {
    public static void main(String[] args) {
        String s="abaccde";
        char ch=firstReapeatedcharr(s);
        System.out.println(ch);
    }
    public static char firstReapeatedcharr(String s){
    //     StringBuilder sb=new StringBuilder();
        
    //     for (char ch : s.toCharArray()) {// StringBuilder madhe char present ahe te check karte

    //     if (sb. indexOf(String.valueOf(ch))!=-1) {
    //         return ch;

            
    //     }
    //     sb.append(ch);


    // }
    // return '\0';


    //OR


    HashSet<Character>set=new HashSet<>();
    for (int i = 0; i < s.length(); i++) {
        char ch= s.charAt(i);
        if (set.contains(ch)) {
           
            return ch;
        }
        
        set.add(ch);
        
    }  
    return 0;

}
}
