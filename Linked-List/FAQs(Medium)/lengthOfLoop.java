import java.util.HashMap;
import java.util.Map;
/*

Given the head of a singly linked list, find the length of the loop in the linked list if it exists. 
Return the length of the loop if it exists; otherwise, return 0.
A loop exists in a linked list if some node in the list can be reached again by continuously following the next pointer. 
Internally, pos is used to denote the index (0-based) of the node from where the loop starts.
Note that pos is not passed as a parameter.

Example 1:
https://static.takeuforward.org/content/ProblemSetter-50ZbpwmN
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, pos = 1
Output: 4
Explanation: 2 -> 3 -> 4 -> 5 - >2, length of loop = 4.

Example 2:
https://static.takeuforward.org/content/ProblemSetter-XbyBOQuP
Input: head -> 1 -> 3 -> 7 -> 4, pos = -1
Output: 0
Explanation: No loop is present in the linked list.


Constraints:
0 <= number of nodes in the cycle <= 105
0 <= ListNode.val <= 104
pos is -1 or a valid index in the linked list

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
    public int findLengthOfLoop(ListNode head) 
    {
        // brute
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return 0;
        }
        int count=1; // counts the length of loop (if it exists)
        Map<ListNode,Integer> hash=new HashMap<>();  // stores the frequency of node
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the LL until a node appears again(if loop exists) or the LL is exhausted (if no loop)
        {
            if(hash.containsKey(temp))  // searching for the same node in the map
            {
                ListNode start=temp; // starting point of loop
                temp=temp.next; // moves to the next node
                while(temp!=start) // temp moves until it reaches the starting point of loop again (counting the length)
                {
                    count++;
                    temp=temp.next;
                }

                return count;
            }
            hash.put(temp,1); // storing the node for future searches
            temp=temp.next;
        }
        return 0;  // if the LL exhausts(beacause no node appears again)
    }
 }

 class Solution2
 {
    public int findLengthOfLoop(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return 0;
        }
        int count=1; // counts the length of loop (if it exists)
        Map<ListNode,Integer> hash=new HashMap<>(); // stores the frequency of node
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the LL until a node appears twice(if loop exists) or the LL is exhausted (if no loop)
        {
            hash.put(temp,hash.getOrDefault(temp,0)+1); // storing the node for future searches
            if(hash.get(temp)==2)  // if the frequency of the node is two;
            {
                ListNode start=temp;  // starting point of loop
                temp=temp.next; // moves to the next node
                while(temp!=start)  // temp moves until it reaches the starting point of loop again (counting the length)
                {
                    count++;
                    temp=temp.next;
                }
                return count;
            }
            temp=temp.next;
        }
        return 0; // if the LL exhausts(beacause no node appears again)
    }
 }

 class Solution3 
 {
    public int findLengthOfLoop(ListNode head) 
    {
        // better
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return 0;
        }
        int count=0;
        Map<ListNode,Integer> hash=new HashMap<>(); // stores the position of node
        ListNode temp=head;  // iterator
        while(temp!=null) // traverses the LL until a node appears again (if loop exists) or the LL is exhausted (if no loop)
        {
            if(hash.containsKey(temp))  // searching for the same node in the map
            {
                int val=hash.get(temp); // finds the previous position of node
                int length=count-val; // calculates the effective length of loop by subtracting the current position and the previous position
                return length;
            }
            hash.put(temp,count); // storing the node and position for future searches
            count++; //increaing the position
            temp=temp.next;
        }
        return 0;  // if the LL exhausts(beacause no node appears again)
    }
 }

 class Solution4
 {
     public int findLengthOfLoop(ListNode head) 
     {
        // optimal
        if(head==null || head.next==null)  // if the LL is empty or has one node
        {
            return 0;
        }
        ListNode slow=head; // moves one step
        ListNode fast=head; // moves two step
        while(fast!=null && fast.next!=null) // if the LL exhausts
        {
            slow=slow.next;  // one step
            fast=fast.next.next;  // two step
            if(slow==fast)  // if the slow and fast pointer point to the sane node(if loop exists)
            {
                fast=fast.next;  // moves to the next node
                int count=1;  // counts the length of loop 
                while(fast!=slow) // fast moves until it collides again with slow(counts the length)
                {
                    count++;
                    fast=fast.next;
                }
                return count;
            }
        }
        return 0; // if the LL exhausts(beacause no node appears again)
     }
 }