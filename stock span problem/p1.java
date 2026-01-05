import java.util.Stack;
class Demo{
public static int[]fun(int[]arr){
    Stack<Integer>Stack=new Stack<>();
    int[]result=new int[arr.length];
    for(int i=0;i<arr.length;i++){
        while(!Stack.isEmpty()&&arr[Stack.peek()]<=arr[i]){
            Stack.pop();

        }
        if (Stack.isEmpty()) {
            result[i]=i+1;
        }else{
            result[i]=i-Stack.peek();


        }
        Stack.push(i);
        System.out.println(Stack);
            
        }
    }
        public static void main(String[] args) {
            int[]prices={100,80,60,70,60,75,85};
            int result=fun(prices);
        }
    }
