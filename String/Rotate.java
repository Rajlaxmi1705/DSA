public class Rotate {
    public static void main(String[]args){
        String s1="abcde";
        String s2="sdfgy";
        boolean result=isRotate(s1,s2);
        System.out.println(result);

    }
    public static boolean isRotate(String s1,String s2){
        if(s1.length()!=s2.length()){
            return false;

        }
        String doubled=s1+s1;
        return doubled.contains(s2);
    }
}
