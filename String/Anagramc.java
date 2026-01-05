import java.util.Arrays;

class Anagram{
    public static void main(String[]args){
        String s1="king";
        String s2="ingk";
        boolean result=Anagramc(s1,s2);
        System.out.println(result);
    }
    public static boolean Anagramc(String s1,String s2){
            s1=s1.replaceAll("\\s"," ").toLowerCase();
            s2=s2.replaceAll("\\s"," ").toLowerCase();
            if (s1.length()!=s2.length()) {

                return false;

            }
                char[]arr1=s1.toCharArray();
                char[]arr2=s2.toCharArray();
                Arrays.sort(arr1);
                Arrays.sort(arr2);
            return Arrays.equals(arr1,arr2);
            
    }
}