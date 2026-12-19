
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
Given a special linked list containing n head nodes where every node in the linked list contains two pointers:
‘Next’ points to the next node in the list
‘Child’ pointer to a linked list where the current node is the head

Each of these child linked lists is in sorted order and connected by a 'child' pointer.
Flatten this linked list such that all nodes appear in a single sorted layer connected by the 'child' pointer and return the head of the modified list.

Example 1:
Input: https://static.takeuforward.org/content/ProblemSetter-hVtR9OSV
Output: head -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10 -> 11 -> 12
Explanation: All the linked lists are joined together and sorted in a single level through the child pointer.

Example 2:
Input: https://static.takeuforward.org/content/ProblemSetter-gsamAJrJ
Output: head -> 2 -> 4 -> 5 -> 10 -> 12 -> 13 -> 16 -> 17 -> 20
Explanation: All the linked lists are joined together and sorted in a single level through the child pointer.


Constraints:
n == Number of head nodes
1 <= n <= 100
1 <= Number of nodes in each child linked list <= 100
0 <= ListNode.val <= 1000
All child linked lists are sorted in non-decreasing order

MEDIUM
*/

// Definition for singly Linked List
class ListNode 
{
    int val;
    ListNode next;
    ListNode child;

    ListNode() 
    {
        val = 0;
        next = null;
        child = null;
    }
    ListNode(int data1) 
    {
        val = data1;
        next = null;
        child = null;
    }
    ListNode(int data1, ListNode next1, ListNode next2) 
    {
        val = data1;
        next = next1;
        child = next2;
    }
}

class Solution1 
{
    public ListNode flattenLinkedList(ListNode head) 
    { 
        // brute
        if(head==null) // if the LL is empty
        {
            return head;
        }
        ListNode temp=head; // iterator
        List<Integer> arr=new ArrayList<>(); //list to store all the elements
        while(temp!=null) // adding all the elements of LL to  list
        {
            arr.add(temp.val);
            while(temp.child!=null) // traversing the vertical LL
            {
                arr.add(temp.child.val);
                temp.child=temp.child.child; // traversing vertivally
            }
            temp=temp.next; // traversing horizontally
        }
        Collections.sort(arr);  // sorts the list
        ListNode dummyHead=new ListNode(-1); //stores the head
        ListNode back=dummyHead; // stores the previous node for connecting the links
        for(int i=0;i<arr.size();i++) // creating a vertical LL 
        {
            ListNode newNode=new ListNode(arr.get(i));  // newNode creation
            back.child=newNode; // linking the previous node to the newNode
            back=newNode;  // stores the current node to connect it to the nextNode
        }
        return dummyHead.child; // passing the head of vertical LL
    }
}

class Solution2
{
    public ListNode flattenLinkedList(ListNode head) 
    {  
        // brute
        if(head==null) // if the LL is empty
        {
            return head;
        }
        ListNode temp1=head; // iterator
        List<Integer> arr=new ArrayList<>(); // list to store all the elements
        while(temp1!=null)  // adding all the elements of LL to  list
        {
            ListNode temp2=temp1; // traverses the vertical LL
            while(temp2!=null) // traverses until the vertical LL is empty
            {
                arr.add(temp2.val);
                temp2=temp2.child;  // traversing vertically
            }
            temp1=temp1.next; // traversing horizontally
        }
        Collections.sort(arr);  // sorts the list
        ListNode dummyHead=new ListNode(-1);  //stores the head
        ListNode back=dummyHead; // stores the previous node for connecting the links
        for(int i=0;i<arr.size();i++) // creating a vertical LL 
        {
            ListNode newNode=new ListNode(arr.get(i));  // newNode creation
            back.child=newNode; // linking the previous node to the newNode
            back=newNode;  // stores the current node to connect it to the nextNode
        }
        return dummyHead.child; // passing the head of vertical LL
    }
}

class Solution3 
{
    public ListNode flattenLinkedList(ListNode head) 
    {
        // recursive optimal 
        if(head==null || head.next==null) // if the LL is at the tail or if the LL is empty
        {
            return head;
        }
        ListNode mergedHead=flattenLinkedList(head.next); // recursively moves towards the tail of LL
        head=mergeList(head,mergedHead); // merges current vertical list head with already flattened list to its right 
        return head; // returns the head of the merged list
    }
    public ListNode mergeList(ListNode head1,ListNode head2) // merges two LL in ascending order in vertical order
    {
        ListNode temp1=head1; // pointer at LL1
        ListNode temp2=head2; // pointer at LL2
        ListNode dummyHead=new ListNode(-1); // stores the head
        ListNode current=dummyHead; // iterator 
        while(temp1!=null && temp2!=null) //traverses until one of the LL exhausts
        {
            if(temp1.val<temp2.val) // if value of node in temp1 is less than value of node in temp2
            {
                current.child=temp1; // connecting the previous node to the newNode
                current=temp1; // moving the pointer to the child node
                temp1=temp1.child;  // moving the LL1 to the nextNode
            }
            else // if value of node in temp2 is less than or equal to value of node in temp1
            {
                current.child=temp2; // connecting the previous node to the newNode
                current=temp2;  // moving the pointer to the child node
                temp2=temp2.child; // moving the LL2 to the nextNode
            }
            current.next=null; // shutting the next pointer to prevent horizontal iteration
        }
        if(temp1!=null) // if LL1 is not  exhausted
        {
            current.child=temp1;  // connecting the LastNode of the new LL to LL1
        }
        else if(temp2!=null)  // if LL2 is not  exhausted
        {
            current.child=temp2; // connecting the LastNode of the new LL to LL2
        }
        return dummyHead.child;  // passing the head of vertical LL
    }
}