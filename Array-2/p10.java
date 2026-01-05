class Solution{
    public static void main(String[] args) {
        int[]nums={2,10,6,5,4,1,8,7};
        int result=minDeletion(nums);
        System.out.println(result);
    }
    public static int minDeletion(int[]nums){
        int n=nums.length;
        int minindex=0;
        int maxindex=0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]<nums[minindex])
            minindex=i;
            if(nums[i]>nums[maxindex])
            maxindex=i;               
            
        }
        int frontremove=Math.max(minindex,maxindex)+1;
        int backremove=n-Math.min(minindex,maxindex);
        int bothremove=Math.min(minindex,maxindex)+1+(n-Math.max(minindex,maxindex));
        return Math.min(backremove, Math.min(frontremove,bothremove));
    }
}