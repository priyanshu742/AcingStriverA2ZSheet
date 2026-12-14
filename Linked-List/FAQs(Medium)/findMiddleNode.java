
/*Definition for Singly Linked List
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

Given the head of a singly Linked List, return the middle node of the Linked List.
If the Linked List has an even number of nodes, return the second middle one.

Example 1:
Input: head -> 3 -> 8 -> 7 -> 1 -> 3
Output(value at returned node): 7
Explanation: There are 5 nodes, so the middle node is the 3rd Node, with value 7.

Example 2:
Input: head -> 2 -> 9 -> 1 -> 4 -> 0 -> 4
Output(value at returned node): 4
Explanation: There are 6 nodes, thus both the 3rd and 4th nodes are middle. So the 2nd middle node (4th Node) is returned with value 4.


Constraints:
1 <= number of Nodes in the Linked List <= 105
-104 <= ListNode.val <= 104

EASY
*/

class Solution1
{
    public ListNode middleOfLinkedList(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return head;
        }
        int count=0; // stores the length of LL
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the entire list
        {
            count++;
            temp=temp.next;
        }
        int mid=(count/2)+1; // middle node
        temp=head; // reinitialising
        while(temp!=null) /// traverses again to reach the middle node
        {
            mid--;
            if(mid==0)
            {
               break;
            }
            temp=temp.next;
        }
        return temp;
    }
}

class Solution2 
{
    public ListNode middleOfLinkedList(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return head;
        }
        ListNode slow=head; // moves one step
        ListNode fast=head;  // moves two step
        while(fast!=null && fast.next!=null) // traverses until the fastpointer reaches the last node(in odd LL) or null(in even LL) and slowPointer reaches the required middleNode
        {
            slow=slow.next; // one step
            fast=fast.next.next; // two steps
        }
        return slow;
    }
}

