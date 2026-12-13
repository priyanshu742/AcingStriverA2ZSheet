
/*

Given the head of a singly linked list representing a positive integer number. 
Each node of the linked list represents a digit of the number, with the 1st node containing the leftmost digit of the number and so on. 
The task is to add one to the value represented by the linked list and return the head of a linked list containing the final value.
The number will contain no leading zeroes except when the value represented is zero itself.

Example 1:
Input: head -> 1 -> 2 -> 3
Output: head -> 1 -> 2 -> 4
Explanation: The number represented by the linked list = 123.
123 + 1 = 124.

Example 2:
Input: head -> 9 -> 9
Output: head -> 1 -> 0 -> 0
Explanation: The number represented by the linked list = 99.
99 + 1 = 100.


Constraints:
0 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 9
No leading zeroes in the value represented.

EASY
*/

// Definition of singly linked list:

import java.util.ArrayList;
import java.util.List;

class ListNode 
{
    int val;
    ListNode next;
    ListNode() 
    {
        val = 0;
        next = null;
    }
    ListNode(int data1) 
    {
        val = data1;
        next = null;
    }
    ListNode(int data1, ListNode next1) 
    {
        val = data1;
        next = next1;
    }
}

class Solution1 
{
    public ListNode addOne(ListNode head) 
    {
        // brute
        // fails for number with 19 digits or more
        if(head==null) // if the LL is empty
        {
            return null;
        }
        List<Integer> arr=new ArrayList<>(); // stores the digits
        ListNode temp=head; // iterator
        while(temp!=null) // extracting digits
        {
            arr.add(temp.val);
            temp=temp.next; 
        }
        long n=0; // number
        for(int i=0;i<arr.size();i++) // building the number from list
        {
            n=n*10+arr.get(i);
        }
        long res=n+1; // resultant number after addition
        ListNode dummyHead=new ListNode(-1); // storing the Head
        while(res!=0)
        {
            long digit=res%10; // extracting digits
            ListNode newNode=new ListNode((int)digit,dummyHead.next); //creating a newNode
            dummyHead.next=newNode; // connecting the dummyHead to the new Node
            res=res/10; // cutting the number
            // -1->1->2->4
        }
        return dummyHead.next;
    }
}

class Solution2 
{
    public ListNode addOne(ListNode head) 
    {
        // better
        if(head==null)  // if the LL is empty
        {
            return null;
        }
        int carry=calculate(head); // performs addition
        if(carry==1) // if an additional node is needed (9999)
        {
            ListNode newNode=new ListNode(1); // newNode creation with value 1
            newNode.next=head; // connecting the newNode to the Head
            head=newNode; 
        }
        return head;
    }
    public int calculate(ListNode temp)
    {
        if(temp==null) // if the LL is exhausted
        {
            return 1;
        }
        int carry=calculate(temp.next); // breaking the LL until one node is left
        temp.val=temp.val+carry; // performing additon either with 0 or 1
        if(temp.val<10) // if value is less than 10,immeditaly breaks the recursion
        {
            return 0; // passes 1
        }
        temp.val=0;  // if value is greater than 10,sets value as 0 and passes 1 over
        return 1;
    } 
}

class Solution3 
{
    public ListNode addOne(ListNode head) 
    {
        // optimal
        if(head==null)  // if the LL is empty
        {
            return null;
        }
        ListNode newHead=reverse(head); // reveresing the list to access the lastNode
        ListNode temp=newHead; // performing addition from the lastNode
        int carry=1; // acts as the first addition one
        while(temp!=null) // breaks if it reaches the first element or node data is less than 10
        {
            temp.val=temp.val+carry; // addition with 1 
            if(temp.val<10) // if data is less than 10 immeditaly breaks the loop
            {
                carry=0;
                break;
            }
            else // if data is greater than 10 
            {
                temp.val=0; // sets value as 0 and makes carry=1 
                carry=1;
            }
            temp=temp.next;
        }
        if(carry==1) // if an additional node is needed (9999)
        {
            ListNode newNode=new ListNode(1); // newNode creation with value 1
            ListNode finalHead=reverse(newHead); // reversing the LL to obtain the forward order
            newNode.next=finalHead; // connecting the newNode to the original Head
            return newNode;
        }
        ListNode finalHead=reverse(newHead); // reversing the LL to obtain the forward order
        return finalHead;
    }
    public ListNode reverse(ListNode head) // reverses the LL 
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