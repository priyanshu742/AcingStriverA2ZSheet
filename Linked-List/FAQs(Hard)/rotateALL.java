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

/*

Given the head of a singly linked list containing integers, shift the elements of the linked list to the right by k places and return the head of the modified list. 
Do not change the values of the nodes, only change the links between nodes.

Example 1:
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, k = 2
Output: head -> 4 -> 5 -> 1 -> 2 -> 3
Explanation:
List after 1 shift to right: head -> 5 -> 1 -> 2 -> 3 -> 4.
List after 2 shift to right: head -> 4 -> 5 -> 1 -> 2 -> 3.

Example 2:
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, k = 4
Output: head -> 2 -> 3 -> 4 -> 5 -> 1
Explanation:
List after 1 shift to right: head -> 5 -> 1 -> 2 -> 3 -> 4.
List after 2 shift to right: head -> 4 -> 5 -> 1 -> 2 -> 3.
List after 3 shift to right: head -> 3 -> 4 -> 5 -> 1 -> 2.
List after 4 shift to right: head -> 2 -> 3 -> 4 -> 5 -> 1.


Constraints:
0 <= number of nodes in the linked list <= 105
-104 <= ListNode.val <= 104
0 <= k <= 5 * 105
k may have values greater than number of nodes in the linked list.

MEDIUM
*/

class Solution1 
{
    public ListNode rotateRight(ListNode head, int k) 
    {
        // optimal
        if(head==null || head.next==null || k==0) // if LL is empty or LL has one node or k==0;
        { 
            return head;
        }
        int length=1; // counts the length of LL
        ListNode tail=head; // moves to the tail of LL
        while(tail.next!=null) // traverses till the tail
        {
            length++;
            tail=tail.next;
        }
        k=k%length; // calculating the effective rotation steps
        if(k==0) // if k is a multiple of length
        {
            return head;
        }
        tail.next=head; // connecting the tail to the head of LL
        int pos=length-k; // calculating the position of tail of rotated LL
        ListNode newTail=find(head,pos); // finds the tail of rotated LL
        head=newTail.next; // newHead of rotated LL
        newTail.next=null; // shutting the end of rotated LL;
        return head;
    }
    public ListNode find(ListNode temp,int k) // finds the KthNode
    {
        k--;
        while(temp!=null && k!=0)
        {
            k--;
            temp=temp.next;
        }
        return temp;
    } 
}

class Solution2 
{
    public ListNode rotateRight(ListNode head, int k) 
    {
        // reverses the LL from head to (length-k)th node
        // reverses the LL from (length-k+1)th node to tail
        // reverses the LL from head to tail
        // better
        if(head==null || head.next==null || k==0) // if LL is empty or LL has one node or k==0;
        { 
            return head;
        }
        int length=findLength(head); // length of LL
        k=k%length;  // calculating the effective rotation steps
        if(k==0) // if k is a multiple of length
        {
            return head;
        }
        ListNode temp=head; // storing the head
        ListNode kthNode=find(head,length-k); // finds the endNode before reversal
        if(kthNode==null) // if the LL exhausts before taking (length-k) steps
        {
            return head;
        }
        ListNode nextNode=kthNode.next;  // stores the frontNode of (length-k)thNode for future
        kthNode.next=null;  // disconnecting the end of the (length-k)thNode Node from LL
        reverseLL(head); //reversing the LL
        head=kthNode;  // newHead after 1st reversal
        ListNode prevLast=temp; // storing the tail of LL after reversal
        ListNode tail=reverseLL(nextNode); // reversing the LL from (length-k+1)th node to the tail
        prevLast.next=tail; // connecting the tail of previous reversed LL to the tail
        return reverseLL(head); // reversing the enitre LL
    }
    public int findLength(ListNode temp) // finds the total length of LL
    {
        int count=0;
        while(temp!=null)
        {
            count++;
            temp=temp.next;
        }
        return count;
    }
    public ListNode find(ListNode temp,int k) // finds the kthNode after reversing
    {
        k--;
        while(temp!=null && k!=0)
        {
            k--;
            temp=temp.next;
        }
        return temp;
    }
    public ListNode reverseLL(ListNode head) // reverses the LL 
    {
        ListNode current=head;
        ListNode back=null;
        while(current!=null)
        {
            ListNode front=current.next;
            current.next=back;
            back=current;
            current=front;
        }
        return back;
    }  
}