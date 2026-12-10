import java.util.ArrayDeque;
import java.util.Deque;

/*

You are given the head of a doubly linked list.
Reverse the list in-place and return the new head of the reversed list.

Example 1:
Input: head = [10, 20, 30]
Output: [30, 20, 10]

Example 2:
Input: head = [1, 3, 5, 7, 9]
Output: [9, 7, 5, 3, 1]


Constraints:
1 <= number of nodes <= 106
0 <= node.val <= 104

EASY
*/

/*
class ListNode {
    int data;
    ListNode prev, next;
    ListNode(int val) {
        this.data = val;
        this.prev = null;
        this.next = null;
    }
}
*/

class Solution1 
{
    public ListNode reverseDLL(ListNode head) 
    {
        // brute
        //using a stack 
        Deque<Integer> stack=new ArrayDeque<>();
        ListNode temp=head;
        while(temp!=null) // traversing the till the last elemeent
        {   
            stack.push(temp.data); // maintaining the sequence
            temp=temp.next;
        }
        temp=head;
        while(temp!=null)  // again traversing the till the last elemeent and assigning values
        {
            temp.data=stack.pop(); // popping in reverse order
            temp=temp.next;
        }
        return head;
    }
}

class Solution2 
{
    public ListNode reverseDLL(ListNode head) 
    { 
        // optimal
        if(head==null || head.next==null) // if DLL is empty or has one element
        {
            return head;
        }
        ListNode back=null; // element to preserve the value
        ListNode current=head; // here current works as temp
        while(current!=null) // traversing till the last element
        {
            back=current.prev; // preserving the value
            current.prev=current.next; // swapping the links
            current.next=back; // swapping the links

            current=current.prev; // iterating forward
        }
        return back.prev; // back is now at the second last node(or the new second node after reversal)
    }
}

