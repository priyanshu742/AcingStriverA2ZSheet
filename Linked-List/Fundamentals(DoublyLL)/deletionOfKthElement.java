/*
 
Given the head of a doubly linked list and an integer k, remove the node at the kth position of the linked list and return the head of the modified list.

Example 1:
Input: head = [2, 5, 7, 9], k = 2
Output: head = [2, 7, 9]
Explanation:
The node with value 5 was removed.

Example 2:
Input: head = [2, 5, 7], k = 1
Output: head = [5, 7]
Explanation:
The node with value 2 was removed, note that the head was modified.


Constraints:
n == Number of nodes in the linked list
1 <= n <= 100
0 <= ListNode.val <= 100
1 <= k <= n

EASY
*/


class Solution 
{
    public ListNode deleteKthElement(ListNode head, int k) 
    {
        if(head==null) // if the DLL is empty
        {
            return head;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null) // stopping at the kth position
        {
            count++;
            if(count==k)
            {
                break;
            }
            temp=temp.next;
        }
        ListNode back=temp.prev; // previous element
        ListNode front=temp.next; // next element
        if(front==null && back==null) // if the DLL only has one element
        {
            return null;
        }
        else if(back==null) // if k=1 (points to the first element of the DLL)
        {
            front.prev=null; // new head previous is null
            temp.next=null; // fixing the old head (not necessary)
            return front;
        }
        else if(front==null) // if k=N (points to the tail of the DLL) 
        {   
            back.next=null; // last second element points to null
            temp.prev=null; // fixing the old tail (not necessary)
            return head;
        }
        back.next=front; // skipping the kth node
        front.prev=back;  // skipping the kth node
        temp.next=null; // removing the previous link of the kth node (not necessary)
        temp.prev=null; // removing the next link of the kth node (not necessary)
        return head;
    }
}