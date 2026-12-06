
/*

You are given the head of a singly linked list. Your task is to return the number of nodes in the linked list.

Example 1:
Input: head = [1, 2, 3, 4, 5]
Output: 5

Example 2:
Input: head = [8, 6]
Output: 2

Constraints:
0 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 104

EASY
*/

class Solution 
{
    public int getLength(ListNode head) 
    {
        int count=0;
        ListNode temp=head;
        while(temp!=null)
        {
            count++;
            temp=temp.next;
        }
        return count;
    }
}