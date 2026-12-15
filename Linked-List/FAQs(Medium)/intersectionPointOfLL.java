import java.util.HashSet;
import java.util.Set;

/*

Given the heads of two linked lists A and B, containing positive integers. Find the node at which the two linked lists intersect. 
If they do intersect, return the node at which the intersection begins, otherwise return null.
The Linked List will not contain any cycles. The linked lists must retain their original structure, given as per the input, after the function returns.

Note: for custom input, the following parameters are required(your program is not provided with these parameters):
intersectVal - The value of the node where the intersection occurs. This is -1 if there is no intersected node.
skipA - The number of nodes to skip ahead in listA (starting from the head) to get to the intersected node(-1 if no intersection).
skipB - The number of nodes to skip ahead in listB (starting from the head) to get to the intersected node(-1 if no intersection).
listA - The first linked list.
listB - The second linked list.

Example 1:
Input: listA: intersectVal = 4, skipA = 3, skipB = 2, head -> 1 -> 2 -> 3 -> 4 -> 5, listB: head -> 7 -> 8 -> 4 -> 5
https://static.takeuforward.org/content/ProblemSetter-9Sg1d-Lo
Output(value at returned node is displayed): 4
Explanation: The two lists have nodes with values 4 and 5 as their tails.

Example 2:
Input: listA: intersectVal = -1, skipA = -1, skipB = -1, head -> 1 -> 2 -> 3, listB: head -> 8 -> 9
https://static.takeuforward.org/content/ProblemSetter-kI64Tdm8
Output(value at returned node is displayed): null
Explanation: The two lists do not intersect.


Constraints:
m == number of nodes in listA.
n == number of nodes in listB.
1 <= m, n <= 5 * 104
0 <= ListNode.val <= 104
0 <= skipA < m
0 <= skipB < n
intersectVal, skipA, skipB is -1 if listA and listB do not intersect.
intersectVal == listA[skipA] == listB[skipB] if listA and listB intersect.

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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        // brute
        if(headA==null || headB==null) // if any one of the LL is empty then there is no intersection
        {
            return null;
        }
        ListNode temp1=headA; // iterator for LL1
        while(temp1!=null) // traverses entire LL1
        {
            ListNode temp2=headB; // iterator for LL2
            while(temp2!=null) // traverses entire LL2 for each node of LL1
            {
                if(temp1==temp2)
                {
                    return temp1;
                }
                temp2=temp2.next;
            }
            temp1=temp1.next;
        }
        return null; // if no intersection is found

    }
}

class Solution2 
{
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        // better
        if(headA==null || headB==null) // if any one of the LL is empty then there is no intersection
        {
            return null;
        }
        ListNode temp1=headA; // iterator for LL1
        ListNode temp2=headB;  // iterator for LL2
        Set<ListNode> unique=new HashSet<>(); // Set to store all unique values of LL2
        while(temp2!=null) // adds all the elements of LL2
        {
            unique.add(temp2);
            temp2=temp2.next;
        }
        while(temp1!=null)  // traverses entire LL1
        {
            if(unique.contains(temp1)) //searches for the node in the Set
            {
                return temp1;
            }
            temp1=temp1.next;
        }
        return null; // if no intersection is found
    }
}

class Solution3 
{
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        if(headA==null || headB==null) // if any one of the LL is empty then there is no intersection
        {
            return null;
        }
        ListNode temp1=headA; // iterator for LL1
        ListNode temp2=headB; // iterator for LL2
        int n1=0; // size of LL1
        int n2=0; // size of LL2
        while(temp1!=null) // counting length of LL1
        {
            n1++;
            temp1=temp1.next;
        }
        while(temp2!=null) // counting length of LL2
        {
            n2++;
            temp2=temp2.next;
        }
        if(n1>n2) // if LL1 is bigger than LL2
        {
            return collisionPoint(headA,headB,n1-n2); // (smaller LL , Larger LL, diff)
        }
        else // if LL2 is bigger than or equal to LL1
        {
            return collisionPoint(headB,headA,n2-n1);  // (smaller LL , Larger LL, diff)
        }
    }
    public ListNode collisionPoint(ListNode temp1,ListNode temp2,int d)  // (smaller LL , Larger LL, diff)
    {
        for(int i=0;i<d;i++) // jumps the larger LL to match the length of smaller LL
        {
            temp1=temp1.next;
        }
        while(temp1!=temp2) // breaks as soon as both the nodes are equal(same)
        {
            temp1=temp1.next;
            temp2=temp2.next;
        }
        return temp1;
    }
}

class Solution4
{
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        if(headA==null || headB==null) // if any one of the LL is empty then there is no intersection
        {
            return null;
        }
        ListNode temp1=headA; // iterator for LL1
        ListNode temp2=headB; // iterator for LL2
        while(temp1!=temp2) 
        {
            temp1=temp1.next;
            temp2=temp2.next;
            if(temp1==temp2) // if the nodes are equal
            {
                return temp1;
            }
            if(temp1==null) // when the LL1 reaches the end , connecting it to LL2
            {
                temp1=headB;
            }
            if(temp2==null) // when the LL2 reaches the end , connecting it to LL1
            {
                temp2=headA;
            }
        }
        return temp1; 
    }
}

