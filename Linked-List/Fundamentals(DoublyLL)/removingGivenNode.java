
/*

Given a node's reference within a doubly linked list, remove that node from the linked list while preserving the list's integrity.
You will only be given the node's reference, not the head of the list. It is guaranteed that the given node will not be the head of the list.

Example 1:
Input: head = [1, 3, 5], node = 3
Output: [1, 5]
Explanation:
The referenced node with value 3 was removed.

Example 2:
Input: head = [1, 3, 7], node = 7
Output: head = [1, 3]
Explanation:
The referenced node with value 7 was removed.


Constraints:
2 <= Number of nodes in the list <= 100
0 <= ListNode.val <= 100
Node is guaranteed to be a part of the linked list and will not be the head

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
    public void deleteGivenNode(ListNode node) 
    {
        ListNode back=node.prev; // node before the given node
        ListNode front=node.next; /// node after the given node
        if(front==null) // if the node is the tail
        {
            back.next=null; // second last element points to null now
            node.prev=null;  // fixing the old tail (not necessary)
            return ;
        }
        back.next=front; // skipping the node
        front.prev=back; // skipping the node
        node.next=null; // breaking the links of the deleted node (not necessary)
        node.prev=null;  // breaking the links of the deleted node (not necessary)
    }
}

class Solution2 
{
    // extra conditions added
    public void deleteGivenNode(ListNode node) 
    {
        ListNode back=node.prev; // node before the given node
        ListNode front=node.next; /// node after the given node
        if(front==null && back==null) // if the DLL only has one element (not applicable)
        {
            return ;
        }
        if(back==null)  // if the node is the head (not applicable)
        {
            ListNode oldHead=node; // storing the head  (not necessary)
            node=node.next; // moving the head forward
            node.prev=null; // making the new head's previous poiner as null
            oldHead.next=null; // fixing the old head (not necessary)
            return ;
        }
        if(front==null) // if the node is the tail
        {
            back.next=null; // second last element points to null now
            node.prev=null;  // fixing the old tail (not necessary)
            return ;
        }
        back.next=front; // skipping the node
        front.prev=back; // skipping the node
        node.next=null; // breaking the links of the deleted node (not necessary)
        node.prev=null;  // breaking the links of the deleted node (not necessary)
    }
}