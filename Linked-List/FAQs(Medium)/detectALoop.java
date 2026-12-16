import java.util.HashMap;
import java.util.Map;

/*

Given the head of a singly linked list. Return true if a loop exists in the linked list or return false.
A loop exists in a linked list if some node in the list can be reached again by continuously following the next pointer.
Internally, pos is used to denote the index(0-based) of the node from where the loop starts. Note that pos is not passed as a parameter.

Example 1:
https://static.takeuforward.org/content/ProblemSetter--y2YLT69
Input: head -> 1 -> 2 -> 3 -> 4 -> 5, pos = 1
Output: true
Explanation: The tail of the linked list connects to the node at 1st index.

Example 2:
https://static.takeuforward.org/content/ProblemSetter-vodxuwjV
Input: head -> 1 -> 3 -> 7 -> 4, pos = -1
Output: false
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
    public boolean hasCycle(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return false;
        }
        Map<ListNode,Integer> hash=new HashMap<>(); // stores the frequency of node
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the LL until a node appears again(if loop exists) or the LL is exhausted (if no loop)
        {
            if(hash.containsKey(temp)) // searching for the same node in the map
            {
                return true;
            }
            hash.put(temp,1); // storing the node for future searches
            temp=temp.next;
        }
        return false; // if the LL exhausts(beacause no node appears again)
    }
}

class Solution2 
{
    public boolean hasCycle(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return false;
        }
        Map<ListNode,Integer> hash=new HashMap<>(); // stores the frequency of node
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the LL until a node appears twice(if loop exists) or the LL is exhausted (if no loop)
        {
            hash.put(temp,hash.getOrDefault(temp,0)+1); // storing the node for future searches
            if(hash.get(temp)>=2) // if the frequency of the node is two or more;
            {
                return true;
            }
            temp=temp.next; 
           
        }
        return false;  // if the LL exhausts(beacause no node appears again)

    }
}

class Solution3 
{
    public boolean hasCycle(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return false;
        }
        ListNode slow=head; // moves one step
        ListNode fast=head; // moves two step
        while(fast!=null && fast.next!=null) // if the LL exhausts
        {
            slow=slow.next;  // one step
            fast=fast.next.next;  // two step
            if(slow==fast) // if the slow and fast pointer point to the sane node(if loop exists)
            {
                return true;
            }
        }
        return false; 
    }
}
