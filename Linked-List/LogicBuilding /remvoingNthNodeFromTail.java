
/*

Given the head of a singly linked list and an integer n. 
Remove the nth node from the back of the linked List and return the head of the modified list. 
The value of n will always be less than or equal to the number of nodes in the linked list.

Example 1:
Input: linkedList = 1 -> 2 -> 3 -> 4 -> 5, n = 2
Output: 1 -> 2 -> 3 -> 5
Explanation: The 2nd node from the back was the node with value 4.

Example 2:
Input: linkedList = 5 -> 4 -> 3 -> 2 -> 1, n = 5
Output: 4 -> 3 -> 2 -> 1
Explanation: The 5th node from the back is the first node.


Constraints:
1 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 104
1 <= n <= number of nodes in the Linked List.

EASY
*/


/*Definition for Singly Linked List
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
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        // brute
        int length=0; // counts the total length of LL
        ListNode temp=head; // iterator
        while(temp!=null) // counting the length of LL
        {
            length++;
            temp=temp.next;
        }
        if(length==n) // if n is the head of LL
        {
            ListNode oldHead=head; // storing the old head
            ListNode newHead=head.next; 
            oldHead.next=null; // disconnecting the old node(not necessary)
            return newHead;
        }
        int pos=length-n+1; // calculating the effective position from start
        int count=0;
        temp=head; // reinitialising
        while(temp!=null) // reaches the (n-1)th node
        {
            count++;
            if(count==pos-1) // connects the (n-1)th node to (n+1)th node
            {
                ListNode deleteNode=temp.next; // storing the nth node
                temp.next=deleteNode.next; // connecting the (n-1)th node to (n+1)th node
                deleteNode.next=null; // disconnecting the nth node(not necessary)
                break;
            }
            temp=temp.next;
        }
        return head;

    }
}

class Solution2 
{
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        // brute
        int length=0; // counts the total length of LL
        ListNode temp=head; // iterator
        while(temp!=null) // counting the length of LL
        {
            length++;
            temp=temp.next;
        }
        if(length==n) // if n is the head of LL
        {
            ListNode oldHead=head;  // storing the old head
            ListNode newHead=head.next;
            oldHead.next=null; // disconnecting the old node(not necessary)
            return newHead;
        }
        int pos=length-n;  // calculating the effective position from start
        temp=head;  // reinitialising
        while(temp!=null) // reaches the (n-1)th node
        {
            pos--;
            if(pos==0)
            {
                break;
            }
            temp=temp.next;
        }
        ListNode deleteNode=temp.next; // storing the nth node
        temp.next=deleteNode.next; // connecting the (n-1)th node to (n+1)th node
        deleteNode.next=null;  // disconnecting the nth node(not necessary)
        return head;
    }
}

class Solution3
{
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        // optimal
        ListNode fast=head; // fast pointer that jumps n positins at the start
        ListNode slow=head; // traditional iterator
        for(int i=0;i<n;i++) // jumps n nodes forward
        {
            fast=fast.next;
        }
        if(fast==null)  // if  n is the head of LL
        {
            ListNode oldHead=head;  // storing the old head
            ListNode newHead=head.next;
            oldHead.next=null; // disconnecting the old node(not necessary)
            return newHead;
        }
        while(fast.next!=null) // moves slow pointer to (n-1)th node
        {
            slow=slow.next;
            fast=fast.next;
        }
        ListNode deleteNode=slow.next; // storing the nth node
        slow.next=deleteNode.next; // connecting the (n-1)th node to (n+1)th node
        deleteNode.next=null;  // disconnecting the nth node(not necessary)
        return head;
    }
}