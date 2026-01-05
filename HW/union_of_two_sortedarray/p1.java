import java.util.ArrayList;
import java.util.HashMap;

class Demo{
    
    public static void main(String[]args){
        int[]arr1={1,2,3,4,5};
        int[]arr2={2,3,4,4,5};
        int[]result=array(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(result[i]);
            
        } 
        
    }
    public static int[]array(int[]arr){
        HashMap<Integer,Integer>hm=new HashMap<>();
        ArrayList <Integer>al=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr1[i],hm.getOrDefault(arr1[i],0)+1);

            
        }
        for(int i=0;i<arr.length;i++){
            hm.put(arr2[i],hm.getOrDefault(arr2[i],0)+1);

        }
        for(int key:hm.keySet()){
            al.add(key);

        }
        return al;

    }
}