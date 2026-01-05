public class p2 {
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
    
    public static int size(Node root){
        int s=1;
        if(root==null){
            return 0;
        }
        if(root.left!=null){
            s++;

        }
        return s+1;

    }
    public static void main(String[] args) {
    //     if (root==null) {
    //     return -1;
        
    // }
    // int left=size(root.left);
    // int right=size(root.right);
    // int max=Math.max(left,right);
    // return max+1;
             int[]arr={1,2,4,null,null,5,null,null,3,null,6,null,null};
            Node root=constructTree(arr);
}

}
