import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/*

Given the head of a sorted doubly linked list of positive distinct integers, and a target integer, 
return a 2D array containing all unique pairs of nodes (a, b) such that a + b == target.
Each pair should be returned as a 2-element array [a, b] with a < b. 
The list is sorted in ascending order. 
If there are no such pairs, return an empty list.

Example 1:
Input: head = [1, 2, 4, 5, 6, 8, 9], target = 7
Output: [[1, 6], [2, 5]]
Explanation:
1 + 6 = 7 and 2 + 5 = 7 are the valid pairs.

Example 2:
Input: head = [1, 5, 6], target = 6
Output: [[1, 5]]
Explanation:
1 + 5 = 6 is the only valid pair.


Constraints:
0 <= number of nodes <= 105
1 <= Node.val <= 105
1 <= target <= 105
The linked list is sorted in strictly increasing order
The linked list contains distinct values

EASY
*/

/*
class ListNode {
    int val;
    ListNode next;
    ListNode prev;
    
    ListNode(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}
*/

class Solution1
{
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) 
    {
        // brute
        List<List<Integer>> result=new ArrayList<>(); // to store all the pairs
        if(head==null) // if the LL is empty
        {
            return result;
        }
        ListNode temp1=head;  // pointer at the start of LL
        while(temp1!=null) // traverses till the tail
        {
            ListNode temp2=temp1.next; // pointer at the next node of temp1
            while(temp2!=null) // traverses till the tail
            {
                if(temp1.val+temp2.val==target)  // if the calculated sum equals target
                {
                    result.add(List.of(temp1.val,temp2.val)); // adding them as a list
                }
                temp2=temp2.next;
            }
            temp1=temp1.next;
        }
        return result;
    }
}

class Solution2
{
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) 
    {
        // brute with slight optimization
        List<List<Integer>> result=new ArrayList<>(); // to store all the pairs
        if(head==null) // if the LL is empty
        {
            return result;
        }
        ListNode temp1=head; // pointer at the start of LL
        while(temp1!=null)  // traverses till the tail
        {
            ListNode temp2=temp1.next; // pointer at the next node of temp1
            while(temp2!=null  && temp1.val+temp2.val<=target) // traverses till the sum value is less than target or till the tail
            {
                if(temp1.val+temp2.val==target) // if the calculated sum equals target
                {
                    result.add(List.of(temp1.val,temp2.val));  // adding them as a list
                }
                temp2=temp2.next;
            }
            temp1=temp1.next;
        }
        return result;
    }
}

class Solution3 
{
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) 
    {
        // better
        Set<Integer> hash=new HashSet<>(); // stores the previously seen values
        List<List<Integer>> result=new ArrayList<>(); // to store all the pairs
        if(head==null) // if the LL is empty
        {
            return result;
        }
        ListNode temp1=head; // pointer at the start of LL
        while(temp1!=null) // traverses till the tail
        {
            int prefix=target-temp1.val; // calculating the prefix
            if(hash.contains(prefix)) // if the prefix is found previously
            {
                result.add(List.of(prefix,temp1.val)); // adding them as a list
            }
            else
            {
                hash.add(temp1.val); // adding that value in the set
            }
            temp1=temp1.next;
        }
        Collections.reverse(result); // places them in order of occurence
        return result;
    }
}

class Solution4 
{
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) 
    {
        // optimal
        List<List<Integer>> result=new ArrayList<>(); // to store all the pairs
        if(head==null) // if the LL is empty
        {
            return result;
        }
        ListNode left=head; // left pointer at the start of LL
        ListNode right=head;  // right pointer at the tail of LL
        while(right.next!=null) // traverses till the tail
        {
            right=right.next;
        }
        while(left.val<right.val) // if the left is less than right
        {
            int sum=left.val+right.val; // calculated sum
            if(sum==target) // if the calculated sum equals target
            {
                result.add(List.of(left.val,right.val)); // adding them as a list
                left=left.next; // moving forward
                right=right.prev;
            }
            else if(sum<target) // if the sum is less than target
            {
                left=left.next; // moving forward (increasing the sum)
            }
            else  // if the sum is greater than target
            {
                right=right.prev; // moving backward (decreasing the sum)
            }
        }
        return result; 
    }
}