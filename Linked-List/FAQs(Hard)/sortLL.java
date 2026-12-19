import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*

Given the head of a singly linked list. 
Sort the values of the linked list in non-decreasing order and return the head of the modified linked list.

Example 1:
Input: head -> 5 -> 6 -> 1 -> 2 -> 1
Output: head -> 1 -> 1 -> 2 -> 5 -> 6
Explanation: 1 <= 1 <= 2 <= 5 <= 6

Example 2:
Input: head -> 6 -> 5 -> -1 -> -2 -> -3
Output: head -> -3 -> -2 -> -1 -> 5 -> 6
Explanation: -3 <= -2 <= -1 <= 5 <= 6


Constraints:
0 <= number of nodes in the linked list <= 1000
-104 <= ListNode.val <= 104

EASY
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

class Solution1
{
    public ListNode sortList(ListNode head) 
    {
        // brute
        if(head==null || head.next==null)  // if the LL is empty
        {
            return head;
        }
        List<Integer> arr=new ArrayList<>();  //list to store all the elements
        ListNode temp=head;  // iterator
        while(temp!=null)  // adding all the elements of LL to  list
        {
            arr.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(arr);  // sorts the list
        ListNode dummyHead=new ListNode(-1); //stores the head
        ListNode back=dummyHead; // stores the previous node for connecting the links
        for(int i=0;i<arr.size();i++)  // creating a new LL 
        {
            ListNode newNode=new ListNode(arr.get(i));  // newNode creation
            back.next=newNode;  // linking the previous node to the newNode
            back=newNode; // stores the current node to connect it to the nextNode
        }
        return dummyHead.next; // passing the head of new LL
    }
}

class Solution2 
{
    public ListNode sortList(ListNode head) 
    {
        // better
        if(head==null || head.next==null)  // if the LL is empty
        {
            return head;
        }
        List<Integer> arr=new ArrayList<>();  //list to store all the elements
        ListNode temp=head;  // iterator
        while(temp!=null) // adding all the elements of LL to  list
        {
            arr.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(arr); // sorts the list
        temp=head; // reinitialisng
        int index=0;
        while(temp!=null) // copying the sorted data in the original LL
        {
            temp.val=arr.get(index);
            index++;
            temp=temp.next;
        }
        return head; // passing the head of original LL
    }
}

class Solution3
{
    public ListNode sortList(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL has only element or the LL is empty
        {
            return head;
        }
        ListNode middleNode=findMiddle(head); /// finds the middleNode of LL
        ListNode leftHead=head; // head of the left LL
        ListNode rightHead=middleNode.next; // head of the right LL
        middleNode.next=null; // cutting the end of left LL
        leftHead=sortList(leftHead); // returns the head of the sorted left LL
        rightHead=sortList(rightHead); // returns the head of the sorted right LL
        return mergeList(leftHead,rightHead); // merges the left and right LL in ascending order
    }
    public ListNode findMiddle(ListNode head) // finds the middleNode
    {
        ListNode slow=head; // moves one step
        ListNode fast=head; // moves two step
        fast=head.next; // moves one stop forward to stop on middleNode1 in even LL 
        while(fast!=null && fast.next!=null)  // traverses until the fastpointer reaches the last node(in even LL) or null(in odd LL) and slowPointer reaches the middle node
        {
            slow=slow.next; // one step
            fast=fast.next.next; // two step
        }
        return slow; // returns the middleNode
    }
    public ListNode mergeList(ListNode head1,ListNode head2) // merges two LL in ascending order 
    {
        ListNode temp1=head1;// pointer at LL1
        ListNode temp2=head2; // pointer at LL2
        ListNode dummyHead=new ListNode(-1);  // stores the head
        ListNode current=dummyHead;  // iterator 
        while(temp1!=null && temp2!=null) //traverses until one of the LL exhausts
        {
            if(temp1.val<temp2.val) // if value of node in temp1 is less than value of node in temp2
            {
                current.next=temp1; // connecting the previous node to the newNode
                current=temp1;  // moving the pointer to the next node
                temp1=temp1.next;  // moving the LL1 to the nextNode
            }
            else  // if value of node in temp2 is less than or equal to value of node in temp1
            {
                current.next=temp2; // connecting the previous node to the newNode
                current=temp2; // moving the pointer to the child node
                temp2=temp2.next;  // moving the LL2 to the nextNode
            }
        }
        if(temp1!=null) // if LL1 is not  exhausted
        {
            current.next=temp1;  // connecting the LastNode of the new LL to LL1
        }
        else if(temp2!=null)  // if LL2 is not  exhausted
        {
            current.next=temp2; // connecting the LastNode of the new LL to LL2
        }
        return dummyHead.next;
    }
}