import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*

Given the heads of two linked lists, list1 and list2, where each linked list has its elements sorted in non-decreasing order, 
merge them into a single sorted linked list and return the head of the merged linked list.

Example 1:
Input: list1 = head -> 2 -> 4 -> 7 -> 9, list2 = head -> 1 -> 2 -> 5 -> 6
Output: head -> 1 -> 2 -> 2 -> 4 -> 5 -> 6 ->7 -> 9
Explanation: head -> 1 -> 2 -> 2 -> 4 -> 5 -> 6 ->7 -> 9, the underlined nodes come from list2, the others come from list1.

Example 2:
Input: list1 = head -> 1 -> 2 -> 3 -> 4, list2 = head -> 5 -> 6 -> 10
Output: head -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 10
Explanation: head -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 10, the underlined nodes come from list2, the others come from list1.


Constraints:
0 <= number of nodes in list1, list2 <= 5 * 104
-104 <= ListNode.val <= 104
list1 and list2 are sorted in non-decreasing order.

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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) 
    {
        // brute
        ListNode temp=list1; // iterator
        List<Integer> arr=new ArrayList<>(); // list to store all the elements
        while(temp!=null) // adding all the elements of LL1 to  list
        {
            arr.add(temp.val);
            temp=temp.next;
        }
        temp=list2; // initialising to LL2
        while(temp!=null) // adding all the elements of LL2 to  list
        {
            arr.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(arr); // sorting the list
        ListNode dummyHead=new ListNode(-1); // stores the head
        ListNode back=dummyHead; // stores the previous node for connecting the links
        for(int i=0;i<arr.size();i++) // converting the list to LL 
        {
            ListNode newNode=new ListNode(arr.get(i)); // newNode creation
            back.next=newNode; // linking the previous node to the newNode
            back=newNode; // stores the current node to connect it to the nextNode
        }
        return dummyHead.next;

    }
}

class Solution2 
{
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) 
    {
        ListNode temp1=list1; // pointer at LL1
        ListNode temp2=list2;  // pointer at LL2
        ListNode dummyHead=new ListNode(-1); // stores the head
        ListNode current=dummyHead; // iterator 
        while(temp1!=null && temp2!=null) // traverses until one of the LL exhausts
        {
            if(temp1.val<temp2.val) // if value of node in temp1 is less than value of node in temp2
            {
                current.next=temp1; // connecting the previous node to the newNode
                current=temp1; // moving the pointer to the new node
                temp1=temp1.next; // moving the LL1 to the nextNode
            }
            else // if value of node in temp2 is less than or equal to value of node in temp1
            {
                current.next=temp2; // connecting the previous node to the newNode
                current=temp2; // moving the pointer to the new node
                temp2=temp2.next; // moving the LL2 to the nextNode
            }
        }
        if(temp1!=null) // if LL1 is not  exhausted
        {
            current.next=temp1; // connecting the LastNode of the new LL to LL1
        }
        else if(temp2!=null)  // if LL2 is not  exhausted
        {
            current.next=temp2; // connecting the LastNode of the new LL to LL2
        }
        return dummyHead.next;
    }
}