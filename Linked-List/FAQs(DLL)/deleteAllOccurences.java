
/*

Given the head of a doubly linked list and an integer target. 
Delete all nodes in the linked list with the value target and return the head of the modified linked list.

Example 1:
Input: head -> 1 <-> 2 <-> 3 <-> 1 <-> 4, target = 1
Output: head -> 2 <-> 3 <-> 4
Explanation: All nodes with the value 1 were removed.

Example 2:
Input: head -> 2 <-> 3 <-> -1 <-> 4 <-> 2, target = 2
Output: head -> 3 <-> -1 <-> 4
Explanation: All nodes with the value 2 were removed.
Note that the value of head is changed.


Constraints:
0 <= number of nodes in the linked list <= 105
-104 <= ListNode.val <= 104
-104 <= target <= 104

EASY
*/

// Definition of doubly linked list:
class ListNode 
{
    int val;
    ListNode next;
    ListNode prev;
    ListNode() 
    {
        val = 0;
        next = null;
        prev = null;
    }
    ListNode(int data1) 
    {
        val = data1;
        next = null;
        prev = null;
    }
    ListNode(int data1, ListNode next1, ListNode prev1) 
    {
        val = data1;
        next = next1;
        prev = prev1;
    }
}

class Solution1 
{
    public ListNode deleteAllOccurrences(ListNode head, int target) 
    {
        // optimal
        while(head!=null && head.val==target) // if the head contains the target
        {
            ListNode oldHead=head;  // stores the oldHead
            head=head.next; // moving to the newHead
            if(head!=null)  // if the newHead is not null
            {
                head.prev=null; // making the previous pointer of newHead to null
            }
            oldHead.next=null; // disconnecting the deletedNode(not necessary)
        }
        ListNode temp=head; // iterator
        while(temp!=null)  // traverses the entire LL
        {
            ListNode nextNode=temp.next;  // stores for future iteration
            if(temp.val==target) // if the value matches the target
            {
                ListNode front=temp.next; // nextNode
                ListNode back=temp.prev; // previousNode 
                if(front==null) // if the node is the tail of the LL
                {
                    back.next=null; //setting the secondLast node to null
                }
                else
                {
                    back.next=front; // connecting the previous node to the nextnode
                    front.prev=back; // connecting the nextNode to the previousNode
                }
                temp.next=null; // disconnecting the deletedNode(not necessary)
                temp.prev=null; // disconnecting the deletedNode(not necessary)
            }
            temp=nextNode; // moves to the nextNode
        }
        return head;
    }
}

class Solution2 
{
    public ListNode deleteAllOccurrences(ListNode head, int target) 
    {
        // optimal
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the entire LL
        {
            ListNode nextNode=temp.next; // stores for future iteration
            if(temp.val==target) // if the value matches the target
            {
                ListNode front=temp.next; // nextNode
                ListNode back=temp.prev; // previousNode 
                if(temp==head) // if the node is the head;
                {
                    ListNode oldHead=head; // stores the oldHead
                    head=head.next; // moving to the newHead
                    if(head!=null) // if the newHead is not null
                    {
                        head.prev=null; // making the previous pointer of newHead to null
                    }
                    oldHead.next=null; // disconnecting the deletedNode(not necessary)
                }
                else if(front==null) // if the node is the tail of the LL
                {
                    back.next=null;  //setting the secondLast node to null
                    temp.next=null;  // disconnecting the deletedNode(not necessary)
                    temp.prev=null;  // disconnecting the deletedNode(not necessary)
                }
                else // if the node is not head or tail
                {
                    back.next=front; // connecting the previous node to the nextnode
                    front.prev=back; // connecting the nextNode to the previousNode
                    temp.next=null;  // disconnecting the deletedNode(not necessary)
                    temp.prev=null;  // disconnecting the deletedNode(not necessary)
                }
            }
            temp=nextNode; // moves to the nextNode
        }
        return head;
    }
}

class Solution3
{
    public ListNode deleteAllOccurrences(ListNode head, int target) 
    {
        // optimal
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the entire LL
        {
            ListNode nextNode=temp.next; // stores for future iteration
            if(temp.val==target) // if the value matches the target
            {
                ListNode front=temp.next; // nextNode
                ListNode back=temp.prev; // previousNode 
                if(temp==head) // if the node is the head;
                {
                    head=temp.next; // moving to the newHead
                }
                if(front!=null) // if the node is not the tail of the LL
                {
                    front.prev=back; // connecting the nextNode to the previousNode
                }
                if(back!=null) // if the node is not head of LL
                { 
                    back.next=front; // connecting the previousNode to the nextNode 
                }
                temp.next=null;  // disconnecting the deletedNode(not necessary)
                temp.prev=null;  // disconnecting the deletedNode(not necessary)
            }
            temp=nextNode; // moves to the nextNode
        }
        return head;
    }
}

