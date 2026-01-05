class Demo{
public static void main(String[]args){
int[]nums={1,1,1};
int result=array(nums);
System.out.print(result);
}
public static int array(int []nums){
int operation=0;
for(int i=1;i<nums.length;i++){
if(nums[i]<=nums[i-1]){
int temp=nums[i-1]-nums[i]+1;
nums[i]+=temp;
operation+=temp;
}
}
return operation;
}
}
//3