import java.util.HashMap;

class Demo {
     public static void main(String[]args){
        int[]arr={3,2,3};
        int result=array(arr);
        System.out.print(result);

    }
    public static int array(int[]arr){
      HashMap<Integer,Integer>hm=new HashMap<>();
      int n=3;
      for(int i=0;i<arr.length;i++){
        hm.put(arr[i],hm.getOrDefault(arr[i], 0)+1);
        if(hm.get(arr[i])>n/2){
            return arr[i];


        }
      } 
      return -1; 
    }
}
//output:3
