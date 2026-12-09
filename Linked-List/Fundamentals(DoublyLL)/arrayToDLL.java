import java.util.List;
/*

Given an array arr, convert it into a doubly linked list and return the head of the list.

Example 1:
Input: arr = [1, 2, 3, 4]
Output: [1, 2, 3, 4]

Example 2:
Input: arr = [7, 7]
Output: [7, 7]

Example 3:
Input: nums = [3]
Output:
head -> 3


Constraints:
n == nums.length
0 <= n <= 100
0 <= nums[i] <= 100

EASY
*/


// Definition for a Node. (self created functions)
class ListNode 
{
    public int data;
    public ListNode prev;
    public ListNode next;
    public ListNode() 
    {
        data = 0;
        prev = null;
        next = null;
    }
    public ListNode(int data) 
    {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
    public ListNode(int data, ListNode prev, ListNode next) 
    {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
};

class Solution 
{
    public ListNode arrayToDoublyLinkedList(List<Integer> arr) 
    {
        if(arr.size()==0) // if the ArrayList is empty
        {
            return null;
        }
        ListNode head=new ListNode(arr.get(0)); // first element as head;
        ListNode back=head; // pointer storing the previous element
        for(int i=1;i<arr.size();i++)
        {
            ListNode temp=new ListNode(arr.get(i),back,null); // connecting the new element to the preivous and forward as null
            back.next=temp; // connecting the tail to the new element
            back=back.next; // prev=temp; //moving the previous pointer forward
        }
        return head;
    }
}