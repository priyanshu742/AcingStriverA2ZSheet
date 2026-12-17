/* 
Given the head of a singly linked list containing integers, reverse the nodes of the list in groups of k and return the head of the modified list. 
If the number of nodes is not a multiple of k, then the remaining nodes at the end should be kept as is and not reversed.
Do not change the values of the nodes, only change the links between nodes.

Example 1:
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, k = 2
Output: head -> 2 -> 1 -> 4 -> 3 -> 5
Explanation: The groups 1 -> 2 and 3 -> 4 were reversed as 2 -> 1 and 4 -> 3.

Example 2:
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, k = 3
Output: head -> 3 -> 2 -> 1 -> 4 -> 5
Explanation: The groups 1 -> 2 -> 3 were reversed as 3 -> 2 -> 1.
Note that 4 -> 5 was not reversed.


Constraints:
1 <= k <= number of nodes in the linked list <= 105
-104 <= ListNode.val <= 104

HARD
*/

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

class Solution 
{
    public ListNode reverseKGroup(ListNode head, int k) 
    {
        ListNode temp=head; // iterator
        ListNode prevLast=null; //stores the endNode of the eachGroup
        while(temp!=null) // traverses till the LL becomes empty
        {
            ListNode kthNode=find(temp,k); // finds the endNode before reversal
            if(kthNode==null) // if the LL exhausts before taking k steps
            {
                if(prevLast!=null)
                {   
                    prevLast.next=temp;  // connects the last reversed Node to the beginning of remaining LL
                }
                break;
            }
            ListNode nextNode=kthNode.next; // stores the frontNode of KthNode for traversal
            kthNode.next=null; // disconnecting the end of the Kth Node from LL
            reverseLL(temp); //reversing the LL
            if(temp==head) // if it is the first reversal
            {
                head=kthNode; //newHead after 1st reversal
            }
            else
            {
                prevLast.next=kthNode; // connecting the lastNode (after reversal) to the new frontNode
            }
            prevLast=temp; // storing the node for future connection
            temp=nextNode; // jumping to (k+1)th node
        }
        return head;
    }
    public void reverseLL(ListNode head) // reverses the LL in k groups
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
}