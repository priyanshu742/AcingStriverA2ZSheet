
import java.util.ArrayDeque;
import java.util.Deque;

/*

Given the head of a singly linked list. Reverse the given linked list and return the head of the modified list.

Example 1:
Input: head = [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]
Explanation: The linked list is reversed by changing the direction of each link between consecutive nodes, resulting in the list [5, 4, 3, 2, 1].

Example 2:
Input: head = [6, 8]
Output: [8, 6]
Explanation: The link between the two nodes is reversed, changing the list from 6->8 to 8->6.


Constraints:
0 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 104

EASY
*/


// Definition of singly linked list:
class ListNode 
{
    int val;
    ListNode next;
    ListNode() 
    {
        val = 0;
        next = null;
    }
    ListNode(int data1) 
    {
        val = data1;
        next = null;
    }
    ListNode(int data1, ListNode next1) 
    {
        val = data1;
        next = next1;
    }
}

class Solution1 
{
    public ListNode reverseList(ListNode head) 
    {
        // brute
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return head;
        }
        Deque<Integer> stack=new ArrayDeque<>(); // stack to store the elements in forward order
        ListNode temp=head; // iterator
        while(temp!=null) // storing elements in stack
        {
            stack.push(temp.val);
            temp=temp.next;
        }
        temp=head; // reinitialising
        while(temp!=null) // replacing data in nodes in reverse order (LIFO)
        {
            temp.val=stack.pop();
            temp=temp.next;
        }
        return head;
        
    }
}

class Solution2 
{
    public ListNode reverseList(ListNode head) 
    {
        // optimal iterative
        if(head==null || head.next==null)   // if the LL is empty or has one node
        {
            return head;
        }
        ListNode back=null; // stores the previous node
        ListNode current=head; // iterator
        while(current!=null)
        {
            ListNode front=current.next; // stores the actual next node
            current.next=back; // connecting the current node to the previous node
            back=current; // storing the current node
            current=front; // iterating forward 
        }
        return back; 
    }
}

class Solution3 
{
    public ListNode reverseList(ListNode head) 
    {
        // recursive
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return head;
        }
        return reverse(head,null);
    }
    public ListNode reverse(ListNode current,ListNode back)
    {
        if(current==null) // if the LL is exhausted
        {
            return back;
        }
        ListNode front=current.next; // stores the actual next node
        current.next=back;  // connecting the current node to the previous node
        return reverse(front,current); // passing the next node as front and current node as back
    } 
}

class Solution4
{
    public ListNode reverseList(ListNode head) 
    {
        // optimal recursive
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return head;
        }
        ListNode newHead=reverseList(head.next); // breaking the LL until one node is left
        ListNode front=head.next; // stores the next node
        front.next=head; // connecting the next node to the previous node
        head.next=null; // remove the old forward link(avoids cycle)
        return newHead; // returns the new head of the reversed LL 
    }
}