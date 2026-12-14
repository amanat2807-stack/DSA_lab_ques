import java.util.*;
class node {
    int val;
    node next;
    node prev;
}
public class Q1 {
    static void main(String[] args) {
        int n= 5;
        node head = null;
        node prev= null;
        for (int i =0;i<5;i++){
            //create a new node
            node newnode= new node();
            newnode.val = i*10;
            newnode.next=null;
            newnode.prev=null;
            //check if head already exists. if not make the head as curr
            if(head==null) head = newnode;
            //now join the curr node
            newnode.prev=prev;
            if(prev!=null) prev.next=newnode;
            prev=newnode;

        }
    }
}
