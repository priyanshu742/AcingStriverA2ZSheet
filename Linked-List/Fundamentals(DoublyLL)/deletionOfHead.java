
/* 

Given the head of a doubly linked list, remove the node at the head of the linked list and return the head of the modified list.
The head is the first node of the linked list.

Example 1:
Input: doublyLinkedList = [1, 2, 3]
Output: [2, 3]
Explanation:
The node with value 1 was removed.

Example 2:
Input: doublyLinkedList = [7]
Output: [ ]
Explanation:
Note that the head has null value after the removal.


Constraints:
n == Number of nodes in the linked list
1 <= n <= 100
0 <= ListNode.data <= 100

EASY
*/


// Definition for a Node. (self created functions)
class ListNode 
{
    public int data;
    public ListNode prev;
    public ListNode next;
    public ListNode() 
    {
        data = 0;
        prev = null;
        next = null;
    }
    public ListNode(int data) 
    {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
    public ListNode(int data, ListNode prev, ListNode next) 
    {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
};

class Solution1
{
    public ListNode deleteHead(ListNode head) 
    {
        if(head==null) // if the DLL is empty
        {
            return head;
        }
        if(head.next==null) // if the DLL has only one element
        {
            return null;
        }
        ListNode oldHead=head; // storing the head  (not necessary)
        head.next.prev=null; // making the 2nd element's previous pointer null
        head=head.next;  // moving the head forward
        oldHead.next=null; // fixing the old head (not necessary)
        return head;
    }
}

class Solution2
{
    public ListNode deleteHead(ListNode head) 
    {
        if(head==null)  // if the DLL is empty
        {
            return head;
        }
        if(head.next==null) // if the DLL has only one element
        {
            return null;
        }
        ListNode oldHead=head;  // storing the head  (not necessary)
        head=head.next; // moving the head forward
        head.prev=null; // making the new head's previous poiner as null
        oldHead.next=null; // fixing the old head (not necessary)
        return head;
    }
}

