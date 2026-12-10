
/*

Given the head of a doubly linked list and two integers X and K, 
insert a new node with value X, before the Kth node of the linked list and return the head of the modified linked list.

Example 1:
Input: head = [1, 3, 5], X = 7, K = 2
Output: head = [1, 7, 3, 5]
Explanation: A node with value 7 was added before the 2nd node.

Example 2:
Input: head = [5], X = 7, K = 1
Output: head = [7, 5]
Explanation: A node with value 7 was added, note that the head was changed.


Constraints:
n == Number of nodes in the linked list
1 <= n <= 100
0 <= ListNode.val <= 100
0 <= X <= 100
1 <= K <= n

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
    public ListNode insertBeforeKthPosition(ListNode head, int X, int K) 
    {
        if(head==null) // if the DLL is empty
        {
            return null;
        }
        if(K==1) // if the DLL only has one element
        {
            ListNode newNode=new ListNode(X,null,head); // newNode creation
            head.prev=newNode; // connecting the old head to the new head
            return newNode;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null)
        {
            count++;
            if(count==K)
            {
                ListNode newNode=new ListNode(X,temp.prev,temp);  // newNode creation
                temp.prev.next=newNode; // connecting the (k-1)th node to the new node
                temp.prev=newNode; // connecting the Kth element to the new Node
                break;
            }
            temp=temp.next;
        }
        return head;
    }
}

class Solution2 
{
    public ListNode insertBeforeKthPosition(ListNode head, int X, int K) 
    {
        if(head==null) // if the DLL is empty
        {
            return null;
        }
        if(K==1) // if the DLL only has one element
        {
            ListNode newNode=new ListNode(X,null,head); // newNode creation
            head.prev=newNode; // connecting the old head to the new head
            return newNode;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null)
        {
            count++;
            if(count==K)
            {
                ListNode back=temp.prev; // (k-1)th element
                ListNode newNode=new ListNode(X,back,temp);  // newNode creation
                back.next=newNode; // connecting the (k-1)th node to the new node
                temp.prev=newNode; // connecting the Kth element to the new Node
                break;
            }
            temp=temp.next;
        }
        return head;
    }
}

class Solution3 
{
    public ListNode insertBeforeKthPosition(ListNode head, int X, int K) 
    {
        if(head==null) // if the DLL is empty
        {
            return null;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null) // travelling to the Kth position
        {
            count++;
            if(count==K)
            {
                break;
            }
            temp=temp.next;
        }
        ListNode back=temp.prev; // storing the (k-1)th element
        if(back==null)
        {
            ListNode newNode=new ListNode(X,null,temp); // newNode creation
            temp.prev=newNode; // connecting to the oldHead to the newHead
            return newNode;
        }
        ListNode newNode=new ListNode(X,back,temp); // newNode creation
        back.next=newNode; // connecting the  (k-1)th element to the newNode
        temp.prev=newNode; // connecting the  kth element to the newNode
        return head;
    }
}