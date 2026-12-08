
/*

Given the head of a singly linked list, delete the tail of the linked list and return the head of the modified list.
The tail is the last node of the linked list.

Example 1:
Input: linkedList = [1, 2, 3]
Output: [1, 2]
Explanation:
The last node was removed.

Example 2:
Input: linkedList = [1]
Output: []
Explanation:
Note that the value of head is null here.


Constraints:
1 <= number of nodes in the Linked List <= 1000
0 <= ListNode.val <= 100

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
    public ListNode deleteTail(ListNode head) 
    {
        if(head==null) // if LL is empty
        {
            return head;
        }
        if(head.next==null) // if LL only has one element 
        {
            head=null;
            return head;
        }
        ListNode temp=head;
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
        temp.next=null;
        return head;
    }
}

class Solution2
{
    public ListNode deleteTail(ListNode head) 
    {
        if(head==null || head.next==null) // if LL is empty or only has one element
        {
            return null;
        }
        ListNode temp=head;
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
        temp.next=null;
        return head;
    }
}