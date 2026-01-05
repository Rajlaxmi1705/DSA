class Findmax{
    static class Node{
        int data;
        ArrayList<Node>children=new ArrayList<>();
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[]args){
       int[]arr={10,20,-1,30,50,-1,60,-1,-1,40,-1,-1};
     Node root=constructTree(arr);
     int result=findMax(root);
      System.out.println(result);

        }
        public static Node constructTree(int[]arr){
          Stack<Node>st=new Stack<>();
            Node root=null;
            for(int val:arr){
            if(val==-1){
                st.pop();
            }else{
                Node node=new Node(root);
                if(!st.isEmpty()){
                    root=node;
                }else{
                    st.peek().children.add(node);
                }
                st.push(node);
            }
             return root;
        }
   
        }
            public static int findMax(Node root){
                int max=root.data;
                for(Node child:root.children){
                    int childMax=findMax(child);
                  if(childMax>findMax){

                  findMax=childMax;
                }
               
            }
             return Max;

        }
    }
    
    
    
    


