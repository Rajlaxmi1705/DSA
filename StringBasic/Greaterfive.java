class Greaterfive {
    public static void main(String[]args){
        int[]arr={2,4,6,8};
        int count=0;

        for(int x:arr){
            if(x>5){
                count++;
            }
        }
        System.out.println(count);
    }
}
