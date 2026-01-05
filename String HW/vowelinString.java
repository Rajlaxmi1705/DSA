class Vowel{
    public static void main(String[]args){
        String s="abcdefiu";
        int count=vowelCount(s);
        System.out.println(count);
    }
    public static int vowelCount(String s){
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                count++;
                
            }

        }
        return count;
    }
}