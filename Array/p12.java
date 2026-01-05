public class p12 {
    
    public static int maxAltitude(int[]gain){
        int maxAltitude=0;
        for (int i = 0; i < gain.length; i++) {
            int Altitude=0;
            for (int j = 0; j <=i; j++) {
                Altitude+=gain[j];
                
            }
            if(Altitude > maxAltitude){
                maxAltitude=Altitude;

            }
            
        }
        return maxAltitude;
        
    }
    public static void main(String[] args) {
        int[]gain={-5,1,5,0,-7};
        System.out.println(maxAltitude(gain));
    }
}
