import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/* 

Given the head of a singly linked list representing a positive integer number. 
Each node of the linked list represents a digit of the number, with the 1st node containing the leftmost digit of the number and so on. 
Check whether the linked list values form a palindrome or not. Return true if it forms a palindrome, otherwise, return false.
A palindrome is a sequence that reads the same forward and backwards.

Example 1:
Input: head -> 3 -> 7 -> 5 -> 7 -> 3
Output: true
Explanation: 37573 is a palindrome.

Example 2:
Input: head -> 1 -> 1 -> 2 -> 1
Output: false
Explanation: 1121 is not a palindrome.


Constraints:
1 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 9
The number represented does not contain any leading zeroes.

MEDIUM
*/

/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int val1) {
        val = val1;
        next = null;
    }

    ListNode(int val1, ListNode next1) {
        val = val1;
        next = next1;
    }
}
 */

class Solution1
{
    public boolean isPalindrome(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return true;
        }
        ListNode temp=head; // iterator
        List<Integer> arr=new ArrayList<>();  // to store elements
        while(temp!=null) // adds all elements in the ArrayList
        {
            arr.add(temp.val);
            temp=temp.next;
        }
        int left=0; // pointer at first element
        int right=arr.size()-1;  // pointer at last element
        while(left<right)
        {
            if(arr.get(left)!=arr.get(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

class Solution2
{
    public boolean isPalindrome(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return true;
        }
        ListNode temp=head; // iterator
        Deque<Integer> stack=new ArrayDeque<>(); // stack to store elements
        while(temp!=null) // pushes all elements in the stack
        {
            stack.push(temp.val);
            temp=temp.next;
        }
        temp=head; // reinitialising
        while(temp!=null) // traverses until the LL is exhausted
        {
            if(stack.pop()!=temp.val) // pops elements in reverse order (LIFO)
            {
                return false;
            }
            temp=temp.next;
        }
        return true;
    }
}


class Solution3 
{
    public boolean isPalindrome(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return true;
        }
        ListNode slow=head; // moves one step
        ListNode fast=head; // moves two step
        while(fast.next!=null && fast.next.next!=null) // traverses until the fastpointer reaches the last node(in odd LL) or lastSecondNode(in even LL) and slowPointer reaches the required middleNode
        {
            slow=slow.next;  // one step
            fast=fast.next.next;  // one step
        }
        ListNode newHead=reverseLL(slow.next); // reversing the second half of LL 
        ListNode left=head; // pointer at first node
        ListNode right=newHead; // pointer at lastNode(after reversing the LL)
        while(right!=null) // traverses until the second half is exhausted
        {
            if(left.val!=right.val)
            {
                reverseLL(newHead); // restoring the original structure of the LL (not necessary)
                return false;
            }
            right=right.next;
            left=left.next;
        }
        reverseLL(newHead); // restoring the original structure of the LL  (not necessary)
        return true;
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
        return back; // returns the head of the reversed LL 
    }
}