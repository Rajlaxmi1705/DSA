import java.util.HashSet;

class FirstRepeated{
    public static void main(String[] args) {
        String s="abccab";
       HashSet<Character>set=new HashSet<>();
       for(int i=0;i<s.length();i++){
        char ch= s.charAt(i);
       
        if (set.contains(ch)) {
            
        System.out.println("repeated: "+ch);
        return;


       }
      set.add(ch);
       
    }
    System.out.println("not found");
}
}


//repeated: c

