import java.util.Stack;

class BinaryTree{
    static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data=data;

        }
    }
static class Pair{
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
    while (!st.isEmpty()) {
        Pair top=st.peek();
        if (top.state==1) {
            ind++;
            if(arr[ind]!=null){
                Node left=new Node(arr[ind]);
                top.node.left=left;
                  st.push(new Pair(left,1));
            }
            top.state++;
            
        }
        else if(top.state==2){
            ind++;
            if(arr[ind]!=null){
                Node right=new Node(arr[ind]);
                top.node.right=right;
                st.push(new Pair(right,1));
            }
             top.state++;

        }else{
            st.pop();

        }
        
    }
    return root;
}
// public static int height(Node root){
// if (root==null){
//     return -1;
// }
// int left=height(root.left);
// int right=height(root.right);
// int max=Math.max(left,right);
// return max+1;
// }
public static int size(Node root){
    if(root==null){
        return 0;
    }
        int s=1;
        s+=size(root.left);
        s+=size(root.right);
        return s;
    
}
public static void main(String[] args) {
    Integer[]arr={1,2,4,null,null,5,null,null,3,null,6,null,null};
    Node root=constructTree(arr);
    // System.out.println(height(root));
    System.out.println(size(root));
}
}