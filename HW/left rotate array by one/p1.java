 class main{
    public static void main (String[]args){
     int[]arr={1,2,3,4,5};
     int[]result=array(arr);
     for(int i=0;i<arr.length;i++){
        System.out.print(result[i]);
     }
  

}
public static int[]array(int[]arr){
    int[]temp=new int[arr.length];
    for(int i=0;i<temp.length-1;i++){
        temp[i]=arr[i+1];
    }
        temp[temp.length-1]=arr[0];
     return temp;
    }
    
    }


