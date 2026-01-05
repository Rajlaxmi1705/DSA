import java.util.*;
class Demo{
    public static void main (String[]args){
        int[]arr={1,2,4,7,7,5};
        int result=secondSmalletst(arr);
   	 System.out.print(result);
 
    }
    public static int secondSmalletst(int[]arr){
HashMap<Integer,Integer>hm=new HashMap<>();
        Arrays.sort(arr);
        int temp=arr[0];
	for(int i=1;i<arr.length-1;i++){
	hm.put(arr[i],hm.getOrDefault( arr[i],0)+1);
	}
 	for(int key:hm.keySet()){
	if (key==temp){
		temp=key;
		}
	}
return temp;
}
	

}
//2
//tc:O(nlog n)
//sc:O(n)


                     

           
    