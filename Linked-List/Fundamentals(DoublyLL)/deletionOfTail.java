
/* 

Given the head of a doubly linked list, remove the node at the tail of the linked list and return the head of the modified list.

The tail is the last node of the linked list.

Example 1:
Input: head = [1, 2, 3]

Output: head = [1, 2]

Explanation:

The node with value 3 was removed.
Example 2:
Input: head = [7]

Output: head = [ ]

Explanation:

Note that the head has null value after the removal.

Constraints:
n == Number of nodes in the linked list
1 <= n <= 100
0 <= ListNode.val <= 100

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
    public ListNode deleteTail(ListNode head) 
    {
        if(head==null) // if the DLL is empty
        {
            return head;
        }
        if(head.next==null) // if DLL only has one element
        {
            return null;
        }
        ListNode temp=head;
        while(temp.next!=null) // traversing till the tail
        {
            temp=temp.next;
        }
        temp.prev.next=null; // breaking the link of the last second element
        temp.prev=null; // fixing the old tail (not necessary)
        return head;

      
    }
}

class Solution2
{
    public ListNode deleteTail(ListNode head) 
    {
        if(head==null) // if the DLL is empty
        {
            return head;
        }
        if(head.next==null) // if DLL only has one element
        {
            return null;
        }
        ListNode temp=head;
        while(temp.next!=null) // traversing till the tail
        {
            temp=temp.next;
        }
        ListNode newTail=temp.prev; // accessing the last second element
        newTail.next=null; // breaking the link of the last second element
        temp.prev=null; // fixing the old tail (not necessary)
        return head;
    }
}