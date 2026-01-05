import java.util.HashMap;

public class Solution {
    public static void main(String[] args) {
        int[]A={1,2,3,4,5,6,7,8,9,10};
        int N=10;
        int S=15;

        HashMap<Integer,Integer>hm=new HashMap<>();
        int preSum=0;
        hm.put(0,0);
        for (int i = 0; i < N; i++) {
                preSum+=A[i];
                if(hm.containsKey(preSum-S)){
                    int Start=hm.get(preSum-S)+1;
                    int end =i+1;
                    System.out.println(Start +" "+ end);
                    return;

                }
        }

        System.out.println("not found");

    }
    
}
