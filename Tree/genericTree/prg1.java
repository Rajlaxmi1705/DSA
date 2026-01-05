import java.util.ArrayList;
import java.util.Stack;

class Node{
    int data;
    ArrayList<Node>children=new ArrayList<>();
    public Node(int data){
        this.data=data;

    }
    public static void main(String[] args) {
        int[]arr={10,20,-1,30,50,-1,60,-1,-1,40,-1,-1};
        Node root=constructTree(arr);
        // System.out.println(root.data);
      
    }
    public static Node constructTree(int[]arr){
        Stack<Node>st=new Stack<>();
        Node root=null;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==-1){
                st.pop();
            }else{
                Node node=new Node(arr[i]);
                if(st.isEmpty()){
                    root=node;
                }else{
                    st.peek().children.add(node);
                }
                st.push(node);
            }
        }
        return root;

    }

}