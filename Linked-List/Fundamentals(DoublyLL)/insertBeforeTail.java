
/*

Given the head of a doubly linked list and an integer X, 
insert a node with value X before the tail of the linked list and return the head of the modified list.

Example 1:
Input: head = [1, 2, 4], X = 3
Output: head = [1, 2, 3, 4]
Explanation: 3 was added before the last node.

Example 2:
Input: head = [4], X = 6
Output: head = [6, 4]
Explanation: 6 was added before 4, note that the head was changed as a result.


Constraints:
n == Number of nodes in the Linked List
1 <= n <= 100
0 <= ListNode.val <= 100
0 <= X <= 100

EASY
*/

/*
// Definition for a Node.
class ListNode {
    public int data;
    public ListNode prev;
    public ListNode next;
    public ListNode();
    public ListNode(int data);
    public ListNode(int data, ListNode prev, ListNode next);
};
*/

class Solution1 
{
    public ListNode insertBeforeTail(ListNode head, int X) 
    {
        if(head.next==null) // if the DLL only has one element
        {
            ListNode newNode=new ListNode(X,null,head); // creating a new node
            head.prev=newNode; // connecting the old head to the new head 
            return newNode;
        }
        ListNode temp=head;
        while(temp.next!=null) // moving to the tail of DLL
        {
            temp=temp.next;
        }
        ListNode back=temp.prev; // last second element
        ListNode newNode=new ListNode(X,back,temp); // new node
        temp.prev=newNode; // connecting the tail to the new node
        back.next=newNode; // connecting last second element to the new Node
        return head;
    }
}

class Solution2 
{
    public ListNode insertBeforeTail(ListNode head, int X) 
    {
        if(head.next==null) // if the DLL only has one element
        {
            ListNode newNode=new ListNode(X,null,head); // creating a new node
            head.prev=newNode; // connecting the old head to the new head 
            return newNode;
        }
        ListNode temp=head;
        while(temp.next!=null) // moving to the tail of DLL
        {
            temp=temp.next;
        }
        ListNode newNode=new ListNode(X,temp.prev,temp); // new node
        temp.prev.next=newNode; // connecting last second element to the new Node
        temp.prev=newNode; // connecting the tail to the new node
        return head;
    }
}
