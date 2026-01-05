class Demo{
public static void main(String[]args){
int[]arr={1,2,3,4,5};
boolean result=array(arr);
System.out.print(result);
}
public static boolean array(int[]arr){
for(int i=0;i<arr.length-1;i++){
  if(arr[i]>arr[i+1]){
  return false;
}
}
return true;
}
}


