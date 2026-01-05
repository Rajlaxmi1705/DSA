public class Solution{
public static void main(String[]args){
    int[]nums={-5,1,5,0,-7};
        int result=highAltitude(nums);
        System.out.println(result);

}
    public static int highAltitude(int[]nums){
        int maxAltitude=0;
        int altitude=0;
        for(int i:nums){
            altitude+=i;
            maxAltitude=Math.max(maxAltitude, altitude);

        }
        return maxAltitude;
    }
}