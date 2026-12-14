
/*

Given the head of a non-empty singly linked list containing integers, delete the middle node of the linked list. 
Return the head of the modified linked list.
The middle node of a linked list of size n is the (⌊n / 2⌋ + 1)th node from the start using 1-based indexing, 
where ⌊x⌋ denotes the largest integer less than or equal to x.

Example 1:
Input: head -> 1 -> 2 -> 3 -> 4 -> 5
Output: head -> 1 -> 2 -> 4 -> 5
Explanation: n = 5.
⌊n / 2⌋ + 1 = 3, therefore middle node has index 3 and so the node with value 3 was deleted.

Example 2:
Input: head -> 7 -> 6 -> 5 -> 4
Output: head -> 7 -> 6 -> 4
Expl﻿anation: n = 4.
⌊n / 2⌋ + 1 = 3, therefore middle node has index 3 and so the node with value 5 was deleted.


Constraints:
1 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 104

EASY
*/

/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
 */

class Solution1 
{
    public ListNode deleteMiddle(ListNode head) 
    {
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return null;
        }
        int count=0; // counts the length of LL
        ListNode temp=head; // iterator
        while(temp!=null) // travereses the entire LL
        {
            count++;
            temp=temp.next;
        }
        int mid=count/2; // node before the middleNode
        temp=head; // reinitialising
        while(temp!=null)
        {
            mid--;
            if(mid==0) // node before the middleNode
            {
                ListNode midDelNode=temp.next; // deletedMiddle
                temp.next=midDelNode.next; // connecting the backNode to the front node
                midDelNode.next=null; // disconnecting the deletedMiddle node(not necessary)
                break;
            }
            temp=temp.next;
        }
        return head;
    }
}

class Solution2 
{
    public ListNode deleteMiddle(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return null;
        }
        ListNode slow=head;  // moves one step
        ListNode fast=head;  // moves two step
        ListNode back=null; // stores the node before the slowNode
        while(fast!=null && fast.next!=null) // traverses until the fastpointer reaches the last node(in odd LL) or null(in even LL) and slowPointer reaches the required middleNode
        {
            back=slow; // stores the node before the slowNode
            slow=slow.next; // one step
            fast=fast.next.next; // two steps
        }
        ListNode midDelNode=slow; // middleNode
        back.next=midDelNode.next; // connecting the backNode to the front node
        midDelNode.next=null; // disconnecting the deletedMiddle node(not necessary)
        return head;
    }
}

class Solution3 
{
    public ListNode deleteMiddle(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return null;
        }
        ListNode slow=head;  // moves one step
        ListNode fast=head;  // moves two step
        fast=head.next.next; // skipping the first iteration for slow to stop one node before midddle node 
        while(fast!=null && fast.next!=null) // traverses until the fastpointer reaches the last node(in odd LL) or null(in even LL) and slowPointer reaches one node before middle node
        {
            slow=slow.next; // one step
            fast=fast.next.next; // two steps
        }
        ListNode midDelNode=slow.next; // middleNode
        slow.next=midDelNode.next;  // connecting the backNode to the front node
        midDelNode.next=null; // disconnecting the deletedMiddle node(not necessary)
        return head;
    }
}