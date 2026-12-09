
/*

Given the head of a singly linked list and an integer X, insert a node with value X at the head of the linked list and return the head of the modified list.

Example 1:
Input: linkedList = [1, 2, 3], X = 7
Output: [7, 1, 2, 3]
Explanation:
7 was added as the 1st node.

Example 2:
Input: linkedList = [], X = 7
Output: [7]
Explanation:
7 was added as the 1st node


Constraints:
0 <= number of nodes in the Linked List <= 1000
0 <= ListNode.val <= 100
0 <= X <= 100

EASY
*/


// Defination of linked list
class ListNode {
    int data;
    ListNode next;

    ListNode() {
        this.data = 0;
        this.next = null;
    }

    ListNode(int x) {
        this.data = x;
        this.next = null;
    }

    ListNode(int x, ListNode next) {
        this.data = x;
        this.next = next;
    }
}


class Solution1 
{
    public ListNode insertAtHead(ListNode head, int X) 
    {
       ListNode n1=new ListNode(X); // creating a new node
       n1.next=head; // connecting the new node to the previous first node
       head=n1; // naming the new node as head
       return head;
    }
}

class Solution2
{
    public ListNode insertAtHead(ListNode head, int X) 
    {
       ListNode n1=new ListNode(X,head); // creating a new node and connecting it to head
       return n1; // returning the new node only which is potentially a head
    }
}

class Solution3 
{
    public ListNode insertAtHead(ListNode head, int X) 
    {
       return new ListNode(X,head); // returning the new node (which is connected to head) which is potentially a head
    }
}