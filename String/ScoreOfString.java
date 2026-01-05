class ScoreOfString{
    public static void main(String[]args){
        String s="hello";
        int result=ScoreString(s);
        System.out.println(result);
    }
    public static int ScoreString(String s){
        int score =0;
        for(int i=0;i<s.length();i++){
            s+=Math.abs(s.charAt(i)-s.charAt(i+1));
        }
         return score;
       
    }
    
}