import java.util.LinkedHashSet;
import java.util.Set;

/*

Given the head of a doubly linked list with its values sorted in non-decreasing order. 
Remove all duplicate occurrences of any value in the list so that only distinct values are present in the list.
Return the head of the modified linked list.

Example 1:
Input: head -> 1 <-> 1 <-> 3 <-> 3 <-> 4 <-> 5
Output: head -> 1 <-> 3 <-> 4 <-> 5
Explanation: head -> 1 <-> 1 <-> 3 <-> 3 <-> 4 <-> 5
The underlined nodes were deleted to get the desired result.

Example 2:
Input: head -> 1 <-> 1 <-> 1 <-> 1 <-> 1 <-> 2
Output: head -> 1 <-> 2
Explanation: head -> 1 <-> 1 <-> 1 <-> 1 <-> 1 <-> 2
The underlined nodes were deleted to get the desired result.


Constraints:
1 <= number of nodes in the linked list <= 105
-104 <= ListNode.val <= 104
Values of nodes are sorted in non-decreasing order.

EASY
*/

// Definition of doubly linked list:
class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode() {
        val = 0;
        next = null;
        prev = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
        prev = null;
    }

    ListNode(int data1, ListNode next1, ListNode prev1) {
        val = data1;
        next = next1;
        prev = prev1;
    }
}


class Solution1
{
    public ListNode removeDuplicates(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has only one node
        {
            return head;
        }
        Set<Integer> unique=new LinkedHashSet<>();  // stores all unique values in original order
        ListNode temp=head; // iterator
        while(temp!=null) // adds all the unique values in the set
        {
            unique.add(temp.val);
            temp=temp.next;
        }
        ListNode dummyHead=new ListNode(-1); // stores the head;
        ListNode tail=dummyHead; // connector
        for(int val : unique)
        {
            ListNode newNode=new ListNode(val); // newNode creation
            tail.next=newNode; // connecting the previousNode to the newNode
            newNode.prev=tail; // connecting the newNode to the previousNode
            tail=tail.next; // moving to the newNode
        }
        ListNode newHead=dummyHead.next; // originalHead
        if(newHead!=null) // disconnecting the dummyHead
        {
            newHead.prev=null;
        }
        return newHead;
    }
}

class Solution2 
{
    public ListNode removeDuplicates(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has only one node
        {
            return head;
        }
        ListNode temp=head; // iterator
        while(temp!=null && temp.next!=null) // traverses till the last element
        {
            ListNode nextNode=temp.next; // stores the nextNode
            while(nextNode!=null && temp.val==nextNode.val)// traverses until next validNode is found
            {
                ListNode duplicate=nextNode; // storing the  duplicateNode
                nextNode=nextNode.next; // moving to the nextValidNode
                duplicate.next=null; // disconnecting the duplicateNode (not necessary)
                duplicate.prev=null; // disconnecting the duplicateNode (not necessary)
            }
            temp.next=nextNode; // connecting to the next validNode
            if(nextNode!=null) // connects the next validNode to the previous Node
            {
                nextNode.prev=temp;
            }
            temp=temp.next; // jumps to the next validNode
        }
        return head;
    }
}

class Solution3
{
    public ListNode removeDuplicates(ListNode head) 
    {
        // optimal 
        if(head==null || head.next==null) // if the LL is empty or has only one node
        {
            return head;
        }
        ListNode temp=head;  // iterator
        while(temp!=null) // traverses till the last element
        {
            ListNode nextNode=temp.next; // stores the nextNode
            ListNode back=temp.prev; // stores the previousNode
            ListNode front=temp.next; // stores the nextNode
            if(back!=null && back.val==temp.val) // if the currentNode value is matching to the previousNode value
            {
                back.next=front; // connecting the previousNode to the nextNode
                if(front!=null) // if the temp is tail ; no connection needed
                {   
                    front.prev=back; // connecting the nextNode to the previousNode
                }
                temp.prev=null; // disconnecting the duplicateNode (not necessary)
                temp.next=null; // disconnecting the duplicateNode (not necessary)
            }
            temp=nextNode; // moves to the nextNode
        }
        return head;

    }
}