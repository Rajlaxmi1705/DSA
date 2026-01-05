import java.util.Stack;
public class p1{

public static class Node {
    int data;
    Node left;
    Node right;
   public Node(int data){
        this.data=data;
        left=right=null;
    }
}
public static class Pair{
    Node node;
    int state;
    public Pair(Node node,int state){
        this.node=node;
        this.state=state;

    }
} 
public static Node constructTree(Integer[]arr){
    Node root=new Node(arr[0]);
    Stack<Pair>st=new Stack<>();
    st.push(new Pair(root,1));
    int ind=0;

    While(!st.isEmpty()){
        pair.top=st.peek();

    }
     if (top.state==1) {
         ind++;
         if(arr[ind]!=null){
            Node leftChild=new Node(arr[ind]);
            top.node.left=leftChild;
            st.push(new Pair(leftChild,1));       
          }
            top.state++;
        
    }
       else if (top.state==2) {
         ind++;
         if(arr[ind]!=null){
            Node rightChild=new Node(arr[ind]);
            top.node.left=rightChild;
            st.push(new Pair(rightChild,1));        
         }
            top.state++;
        
    }else {
        st.pop();

    }


}
return root;
}
    public static int size(Node root){
        if(root==null){
            return 0;
            int s=1;
            s+=size(root.left);
            s+=size(root.right);
            return s+1;
        }
        public static void main(String[]args){
            int[]arr={1,2,4,null,null,5,null,null,3,null,6,null,null};
            Node root=constructTree(arr);
            System.out.println(size(root));


        }
            

        }
    

