
import java.util.HashMap;
import java.util.Map;
/*

Given the head of a singly linked list, the task is to find the starting point of a loop in the linked list if it exists. 
Return the starting node if a loop exists; otherwise, return null.
A loop exists in a linked list if some node in the list can be reached again by continuously following the next pointer. 
Internally, pos denotes the index (0-based) of the node from where the loop starts.
Note that pos is not passed as a parameter.

Example 1:
https://static.takeuforward.org/content/ProblemSetter-9CeYMulT
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, pos = 1
Output(value of the returned node is displayed): 2
Expla﻿nation: The tail of the linked list connects to the node at 1st index.

Example 2:
https://static.takeuforward.org/content/ProblemSetter-VIieMjlM
Input: head -> 1 -> 3 -> 7 -> 4, pos = -1
Output(value of the returned node is displayed): null
Explanation: No loop is present in the linked list.


Constraints:
0 <= number of nodes in the cycle <= 105
0 <= ListNode.val <= 104
pos is -1 or a valid index in the linked list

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
    public ListNode findStartingPoint(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return null;
        }
        Map<ListNode,Integer> hash=new HashMap<>();  // stores the frequency of node
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the LL until a node appears again(if loop exists) or the LL is exhausted (if no loop)
        {
            if(hash.containsKey(temp)) // searching for the same node in the map
            {
                return temp;
            }
            hash.put(temp,1); // storing the node for future searches
            temp=temp.next;
        }
        return null; // if the LL exhausts(beacause no node appears again)
    }
}

class Solution2 
{
    public ListNode findStartingPoint(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return null;
        }
        Map<ListNode,Integer> hash=new HashMap<>(); // stores the frequency of node
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the LL until a node appears twice(if loop exists) or the LL is exhausted (if no loop)
        {
            hash.put(temp,hash.getOrDefault(temp,0)+1); // storing the node for future searches
            if(hash.get(temp)>=2)  // if the frequency of the node is two or more;
            {
                return temp;
            }
            temp=temp.next;
        }
        return null;  // if the LL exhausts(beacause no node appears again)
    }
}

class Solution3 
{
    public ListNode findStartingPoint(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return null;
        }
        ListNode fast=loopExists(head); // checking for loop
        if(fast!=null) // if loop exists then
        {
            ListNode slow=head; // slow starts from the starting point
            while(slow!=fast) // the slow and fast pointer meet at the starting point
            {
                slow=slow.next; // moves one step to starting point
                fast=fast.next; // moves one step to starting point
            }
        }
        return fast; 
    }
    public ListNode loopExists(ListNode head) // returns the node (if the looop exists ) or null(if no loop)
    {
        ListNode slow=head; // moves one step
        ListNode fast=head; // moves two step
        while(fast!=null && fast.next!=null) // if the LL exhausts
        {
            slow=slow.next;  // one step
            fast=fast.next.next;  // two step
            if(slow==fast) // if the slow and fast pointer point to the sane node(if loop exists)
            {
                return fast;
            }
        }
        return null;
    } 
}

class Solution4 
{
    public ListNode findStartingPoint(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return null;
        }
        ListNode slow=head; // moves one step
        ListNode fast=head; // moves two step
        while(fast!=null && fast.next!=null) // if the LL exhausts
        {
            slow=slow.next;  // one step
            fast=fast.next.next;  // two step
            if(slow==fast) // if the slow and fast pointer meet (then loop exists)

            {
                slow=head; // slow starts from the starting point
                while(slow!=fast) // the slow and fast pointer meet at the starting point
                {
                    slow=slow.next; // moves one step to starting point
                    fast=fast.next; // moves one step to starting point
                }
                return slow;
            }
        }
        return null; // if no loop exists
    }
}