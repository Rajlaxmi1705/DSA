class Solution{
    public static int wateringPlant(int[]plants,int capacity){
        int water=capacity;
        int steps=0;
        for(int i=0;i<plants.length;i++){
            if (water<plants[i]) {
                steps+=(i*2);
                water=capacity;
                
            }
            steps+=1;
            water-=plants[i];

        }
         return steps;
    }
    public static void main(String[]args){
        int[]plants={2,2,3,3};
        int capacity=5;
        System.out.println(wateringPlant(plants,capacity));
    }
   

}