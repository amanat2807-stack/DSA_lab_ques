// insert node at beginning
import java.util.*;
class node1 {
    int val;
    node next;
    node prev;
}
public class Q2 {
    static void main(String[] args) {
        int n = 5;
        node head = null;
        node prev = null;
        for (int i = 0; i < 5; i++) {
            //create new node
            node newnode = new node();
            newnode.next = head;
            newnode.prev = null;
            head = newnode;
        }
    }
}
