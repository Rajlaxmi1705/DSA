class Solution {
    public static int largestAltitude(int[] gain) {
        int altitude=0;
        int highest=0;
        for(int g:gain){
            altitude+= g;
            highest=Math.max(altitude,highest);
        }
        return highest;
        
    }
    public static void main(String[]args){
        int[]gain={-5,1,5,0,-7}; 
        int result=largestAltitude(gain);
        System.out.println(result);
    }
}

//o(n),o(1)