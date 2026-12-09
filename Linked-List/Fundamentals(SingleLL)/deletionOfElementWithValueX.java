
/*

Given the head of a singly linked list and an integer X, delete the node with value X and return the head of the modified list.

Example 1:
Input: linkedList = [3, 4, 5], X = 5
Output: [3, 4]
Explanation:
The node with value 5 was removed.

Example 2:
Input: linkedList = [3, 4, 5], X = 7
Output: [3, 4, 5]
Explanation:
No nodes were removed.


Constraints:
n == number of nodes in the Linked list
1 <= n <= 1000
0 <= ListNode.val <= 100
0 <= X <= 100
Number of nodes with value X is either 0 or 1

EASY
*/

/*
Definition of singly linked list:
class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
*/

class Solution1 
{
    public ListNode deleteNodeWithValueX(ListNode head, int X) 
    {
        if(head==null)  // if the LL is empty
        {
            return head;
        }
        if(head.data==X)  // if head contains the value X
        {
            head=head.next;
            return head;
        }
        ListNode temp=head;
        while(temp.next!=null)
        {
            if(temp.next.data==X) // reaching a node before the node with value X
            {
                temp.next=temp.next.next;
                break;
            }
            temp=temp.next;
        }    
       return head;
    }
}

class Solution2
{
    public ListNode deleteNodeWithValueX(ListNode head, int X) 
    {
        if(head==null)  // if the LL is empty
        {
            return head;
        }
        if(head.data==X) // if head contains the value X
        {
            head=head.next;
            return head;
        }
        ListNode prev=null; // maintaining a previous pointer to help connect the list
        ListNode temp=head;
        while(temp!=null)
        {
            if(temp.data==X) // reaching the node with value X
            {
                prev.next=prev.next.next; // prev.next=temp.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }    
       return head;
    }
}