
/*

Given the head of a singly linked list and an integer k, delete the kth node of the linked list and return the head of the modified list.

Example 1:
Input: linkedList = [3, 4, 5], k = 2
Output: linkedList = [3, 5]
Explanation:
The 2nd node with value 4 was removed.

Example 2:
Input: linkedList = [1, 2, 3], k = 1
Output: [2, 3]
Explanation:
The 1st Node was removed, note that the value of the head has changed.


Constraints:
n == number of nodes in the Linked list
1 <= n <= 1000
0 <= ListNode.val <= 100
1 <= k <= n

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
    public ListNode deleteKthNode(ListNode head, int k) 
    {
        if(head==null) // if the LL is empty
        {
            return head;
        }
        if(k==1) // if we have to delete the head
        {
            head=head.next;
            return head;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null)
        {
            count++;
            if(count==k-1) // reaching one position before K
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
    public ListNode deleteKthNode(ListNode head, int k) 
    {
        if(head==null) // if the LL is empty
        {
            return head;
        }
        if(k==1) // if we have to delete the head
        {
            head=head.next;
            return head;
        }
        int count=0;
        ListNode prev=null; // maintaining a previous pointer to help connect the list
        ListNode temp=head;
        while(temp!=null)
        {
            count++;
            if(count==k) // reaching at Kth position 
            {
                prev.next=prev.next.next; // prev.next=temp.next ;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}