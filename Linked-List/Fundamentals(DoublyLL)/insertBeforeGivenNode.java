/*

Given a node's reference within a doubly linked list and an integer X, 
insert a node with value X before the given node in the linked list while preserving the list's integrity.
You will only be given the node's reference, not the head of the list. It is guaranteed that the given node will not be the head of the list.

Example 1:
Input: head = [1, 2, 6], node = 6, X = 7
Output: head = [1, 2, 7, 6]
Explanation: Note that the head was not given to the function.

Example 2:
Input: head = [7, 5, 15], node = 5, X = 10
Output: head = [7, 10, 5, 15]
Explanation: The node with value 5 was referenced, thus the new node was added before the given node.


Constraints:
n == Number of nodes in the Linked List
2 <= n <= 100
0 <= ListNode.val <= 100
0 <= X <= 100
It is guaranteed the given node will be a part of a doubly linked list and will not be its head.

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
    public void insertBeforeGivenNode(ListNode node, int X) 
    {
        ListNode back=node.prev; // element before
        ListNode newNode=new ListNode(X,back,node);  // creating a new Node
        back.next=newNode; //connecting the back element to the newNode
        node.prev=newNode;  // connecting the node to the new node
        return ;
    }
}

// extra conditions added
class Solution2 
{
    public void insertBeforeGivenNode(ListNode node, int X) 
    {
        ListNode back=node.prev; // element before
        ListNode front=node.next; // element after
        if(front==null && back==null) // if the DLL only has one element (not applicable)
        {
            ListNode newNode=new ListNode(X,null,node); //creating a new Node
            node.prev=newNode; // connecting the old head to the new Head
            return ;
        }
        if(back==null) // if the node is head (not applicable)
        {
            ListNode newNode=new ListNode(X,null,node);  //creating a new Node
            node.prev=newNode; // connecting the old head to the new Head
            return ;
        }
        ListNode newNode=new ListNode(X,back,node);  // creating a new Node
        back.next=newNode; //connecting the back element to the newNode
        node.prev=newNode;  // connecting the node to the new node
        return ;
    }
}