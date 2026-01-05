class Digit{
    public static void main(String[]args){
        String s="12ab3c4d";
        int count=digitCount(s);
        System.out.println(count);

    }
    public static int digitCount(String s){
        int count=0;
        for(int i=0;i<s.length();i++){
            if("01234567889".indexOf(s.charAt(i))!=-1){    //dileli Sytyring exist asel tr string det nahitr -1 det
                count++;
            }
        }
        return count;

    }
}