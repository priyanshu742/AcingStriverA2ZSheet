import java.util.ArrayList;

/* 

Given two non-empty linked lists linkedList1 and linkedList2 which represent two non-negative integers.
The digits are stored in reverse order with each node storing one digit.
Add two numbers and return the sum as a linked list.
The sum Linked List will be in reverse order as well.
The Two given Linked Lists represent numbers without any leading zeros, except when the number is zero itself.

Example 1:
Input: linkedList1 = [5, 4], linkedList2 = [4]
Output: [9, 4]
Explanation: linkedList1 = 45, linkedList2 = 4.
linkedList1 + linkedList2 = 45 + 4 = 49.
The sum is 49 and when prepare the linked list we reverse the number [9, 4]

Example 2:
Input: linkedList1 = [4, 5, 6], linkedList2 = [1, 2, 3]
Output: [5, 7, 9]
Explanation: linkedList1 = 654, linkedList2 = 321.
linkedList1 + linkedList2 = 654 + 321 = 975.
The sum is 975 and when prepare the linked list we reverse the number [5, 7, 9]The sum


Constraints:
1 <= Number of nodes in each Linked List <= 100
0 <= value of each node in both Linked List <= 9
It is guaranteed that the list represents a number that does not have leading zeros.

EASY
*/

/*
Definition of singly linked list:
class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
*/

class Solution1
{
    // brute
    // fails for number with 19 digits or more
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        ArrayList<Integer> list1=new ArrayList<>(); // holds the first number in reverse order
        ListNode temp1=l1; // pointer at LL1
        while(temp1!=null) // extracting the digit
        {
            list1.add(temp1.data);
            temp1=temp1.next;
        }
        long n1=0; // first number
        for(int i=list1.size()-1;i>=0;i--) // extracting the digit in correct order
        {
            n1=n1*10+list1.get(i);
        }
        ArrayList<Integer> list2=new ArrayList<>();  // holds the second number in reverse order
        ListNode temp2=l2; // pointer at LL2
        while(temp2!=null)  // extracting the digit
        {
            list2.add(temp2.data);
            temp2=temp2.next;
        }
        long n2=0; // second number
        for(int i=list2.size()-1;i>=0;i--)  // extracting the digit in correct order
        {
            n2=n2*10+list2.get(i);
        }
        long result=n1+n2;  // holds the addition result in correct order
        if(result==0) // handles 0
        {
            return new ListNode(0);
        }
        ArrayList<Integer> ans=new ArrayList<>();  // holds the addition result in correct order
        while(result!=0) // extracting the digit in correct order
        {
            long digit=result%10;
            ans.add((int)digit);
            result=result/10;
        }
        ListNode prev=null; // to hold the previous node
        ListNode node=null; // newNode creation
        for(int i=ans.size()-1;i>=0;i--)  // connecting the digits in reverse order
        {
            node=new ListNode(ans.get(i),prev);
            prev=node; 
        }
        return node;
    }
}

class Solution2
{
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        // optimal
        ListNode dummyHead=new ListNode(0); // stores the head
        ListNode current=dummyHead; // iterator
        ListNode temp1=l1; // pointer at LL1
        ListNode temp2=l2;  // pointer at LL1
        int carry=0; // handles carry
        while(temp1!=null || temp2!=null) // works until both LL are empty
        {
            int sum=carry;
            if(temp1!=null) // if LL1 is not finished
            {
                sum=sum+temp1.data;
            }
            if(temp2!=null) // if LL2 is not finished
            {
                sum=sum+temp2.data;
            }
            ListNode newNode=new ListNode(sum%10); // newNode creation
            carry=sum/10; // extracts the carry
            current.next=newNode; // connecting the previous tail to the newNode
            current=current.next; // moving the new LL forward
            if(temp1!=null) // if LL1 is not finished
            {
                temp1=temp1.next;
            }
            if(temp2!=null) // if LL2 is not finished
            {
                temp2=temp2.next;
            }
        }
        if(carry!=0) // if there is a carry left at the end (Eg- 1 2 6 + 4 1 7 = 5 3 3 1)
        {
            ListNode newNode=new ListNode(carry); // carry newNode creation (here 1)
            current.next=newNode;  // connecting the previous tail to the newNode
        }
        return dummyHead.next; // actual  Head
    }
}

class Solution3 
{
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        // optimal
        ListNode dummyHead=new ListNode(0); // stores the head
        ListNode current=dummyHead; // iterator
        ListNode temp1=l1; // pointer at LL1
        ListNode temp2=l2;  // pointer at LL1
        int carry=0; // handles carry
        while(temp1!=null || temp2!=null || carry!=0) // works until both LL are empty
        {
            int sum=carry;
            if(temp1!=null) // if LL1 is not finished
            {
                sum=sum+temp1.data;
            }
            if(temp2!=null) // if LL2 is not finished
            {
                sum=sum+temp2.data;
            }
            ListNode newNode=new ListNode(sum%10); // newNode creation
            carry=sum/10; // extracts the carry
            current.next=newNode; // connecting the previous tail to the newNode
            current=current.next; // moving the new LL forward
            if(temp1!=null) // if LL1 is not finished
            {
                temp1=temp1.next;
            }
            if(temp2!=null) // if LL2 is not finished
            {
                temp2=temp2.next;
            }
        }
        return dummyHead.next; // actual  Head
    }
}