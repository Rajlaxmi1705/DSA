class Node{
    int data;
    Node next;

    public Node(int data, Node next){
        this.data = data;
        this.next = next;
    }
}

public class LL9{
    public static void main(String[] args) {
        Node l1=new Node(2, new Node(4, new Node(3, null)));
        Node l2=new Node(5,new Node(6,new Node(4, null)));
        Node result=linkList(l1,l2);
        // System.out.print(result);
        printList(result);
    }
    public static Node linkList(Node head1,Node head2 ){
        Node res=new Node(-1,null);
        Node ans=res;
        Node temp1= head1;
         Node temp2= head2;
        int carry=0;
        while (temp1!=null || temp2!= null || carry==0) {
            int sum=0;
            if(temp1!=null){
                sum+=temp1.data;
                temp1=temp1.next;
            }

                if(temp2!=null){
                    sum+=temp2.data;
                    temp2=temp2.next;
                }
                sum+=carry;
                Node node=new Node (sum%10,null);
                ans.next=node;
                carry=sum/10;
            }
             return res.next;
            
        }
        public static void printList(Node head){
            while (head!=null) {
                System.out.print(head.data);
                head=head.next;
                
            }
        }
       
    }
    
