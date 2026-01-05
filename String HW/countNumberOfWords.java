class CountNumberoWords{
    public static void main(String[]args){
        String s="the sky is blue";
        s=s.toLowerCase();
        String[]words=s.split(" ");
        System.out.println("Number of words: "+words.length);

    }
}