import java.util.HashMap;

class Demo{
    public static void main (String[]args){
        int[]arr={2,2,1};
     
        System.out.println(array(arr));
    }
public static int array(int[]arr){
    HashMap<Integer,Integer>hm=new HashMap<>();
    for (int i=0;i<arr.length;i++){
        hm.put(arr[i],hm.getOrDefault(arr[i], 0)+1);
    }

    for (int key : hm.keySet()) {

        return key;
    }
return -1;
}}