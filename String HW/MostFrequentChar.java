import java.util.HashMap;

class MostFrequentChar{
    public static void main(String[]args){
        String s="apple";

        HashMap<Character,Integer>hm=new HashMap<>();
        for (char c : s.toCharArray()) {
            hm.put(c,hm.getOrDefault(c,0)+1);

            
        }
        char mostfreqChar=' ';
        int maxFreq=0;
        for (char key:hm.keySet()) {
            int freq=hm.get(key);
            if (freq>maxFreq) {
                maxFreq=freq;
                mostfreqChar=key;
                
            }

            
        }
        System.out.println( "ans:"+ mostfreqChar);
    }
}