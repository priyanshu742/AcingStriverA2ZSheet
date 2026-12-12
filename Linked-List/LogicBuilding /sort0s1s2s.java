
/*

Given the head of a singly linked list consisting of only 0, 1 or 2.
Sort the given linked list and return the head of the modified list.
Do it in-place by changing the links between the nodes without creating new nodes.

Example 1:
Input: linkedList = [1, 0, 2, 0 , 1]
Output: [0, 0, 1, 1, 2]
Explanation: The values after sorting are [0, 0, 1, 1, 2].

Example 2:
Input: linkedList = [1, 1, 1, 0]
Output: [0, 1, 1, 1]
Explanation: The values after sorting are [0, 1, 1, 1].


Constraints:
0 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 2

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
    public ListNode sortList(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has only one element
        {
            return head;
        }
        int count0=0; // count of 0
        int count1=0; // count of 1
        int count2=0; // count of 2
        ListNode temp=head;  // iterator
        while(temp!=null) // traversing till the tail
        {
            if(temp.data==0) // counting 0's
            {
                count0++;
            }
            else if(temp.data==1)  // counting 1's
            {
                count1++;
            }
            else // counting 2's
            {
                count2++;
            }
            temp=temp.next;
        }
        temp=head; // reinitialising
        while(temp!=null) // replaacing data till the end
        {
            for(int i=0;i<count0;i++) // filling 0's 
            {
                temp.data=0;
                temp=temp.next;
            }
            for(int i=0;i<count1;i++) // filling 1's 
            {
                temp.data=1;
                temp=temp.next;
            }
            for(int i=0;i<count2;i++) // filling 2's 
            {
                temp.data=2;
                temp=temp.next;
            }
        }
        return head;
    }
}

class Solution2 
{
    public ListNode sortList(ListNode head) 
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or has only one element
        {
            return head;
        }
        int count0=0; // count of 0
        int count1=0; // count of 1
        int count2=0; // count of 2
        ListNode temp=head; // iterator
        while(temp!=null) // traversing till the tail
        {
            if(temp.data==0) // counting 0's
            {
                count0++;
            }
            else if(temp.data==1) // counting 1's
            {
                count1++;
            }
            else // counting 2's
            {
                count2++;
            }
            temp=temp.next;
        }
        temp=head; // reinitialising
        while(temp!=null)  // replaacing data till the end
        {
            if(count0!=0) // filling 0's until count is 0
            {
                temp.data=0;
                count0--;
            }
            else if(count1!=0)  // filling 1's until count is 1
            {
                temp.data=1;
                count1--;
            }
            else
            {
                temp.data=2;  // filling 2's until count is 2
                count2--;
            }
            temp=temp.next;
        }
        return head;
    }
}

class Solution3 
{
    public ListNode sortList(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has only one element
        {
            return head;
        }
        ListNode zero=new ListNode(-1); // LL of 0
        ListNode head0=zero; // head of 0LL
        ListNode one=new ListNode(-1); // LL of 1
        ListNode head1=one; // head of 1LL
        ListNode two=new ListNode(-1); // LL of 2
        ListNode head2=two; // head of 2LL
        ListNode temp=head;  // iterator
        while(temp!=null) // traversing till the tail
        {
            if(temp.data==0)  // connecting the zero nodes
            {
                zero.next=temp;
                zero=zero.next;
            }
            else if(temp.data==1)  // connecting the one nodes
            {
                one.next=temp;
                one=one.next;
            }
            else  // connecting the two nodes
            {
                two.next=temp;
                two=two.next;
            }
            temp=temp.next;
        }
        if(one.data==-1) // if there is no 1 in the entire LL
        {
            two.next=null; // shutting the tail of 2LL (prevents infinite LL)
            zero.next=head2.next;  // connecting the end of 0LL to 2LL's head 
            return head0.next;
        }
        two.next=null; // shutting the tail of 2LL (prevents infinite LL)
        zero.next=head1.next; // connecting the end of 0LL to 1LL's head 
        one.next=head2.next; // connecting the end of 1LL to 2LL's head 
        return head0.next;
    }
}


class Solution4 
{
    public ListNode sortList(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has only one element
        {
            return head;
        }
        ListNode zero=new ListNode(-1); // LL of 0
        ListNode head0=zero; // head of 0LL
        ListNode one=new ListNode(-1);  // LL of 1
        ListNode head1=one; // head of 1LL
        ListNode two=new ListNode(-1);  // LL of 2
        ListNode head2=two; // head of 2LL
        ListNode temp=head; // iterator
        while(temp!=null) // traversing till the tail
        {
            if(temp.data==0) // connecting the zero nodes
            {
                zero.next=temp;
                zero=zero.next;
            }
            else if(temp.data==1)  // connecting the one nodes
            {
                one.next=temp;
                one=one.next;
            }
            else  // connecting the two nodes
            {
                two.next=temp;
                two=two.next;
            }
            temp=temp.next;
        }
        two.next=null; // shutting the tail of 2LL (prevents infinite LL)
        if(head1.next==null) // if there is no 1 in the entire LL
        {
            zero.next=head2.next; // connecting the end of 0LL to 2LL's head 
        }
        else
        {
            zero.next=head1.next; // connecting the end of 0LL to 1LL's head 
            one.next=head2.next; // connecting the end of 1LL to 2LL's head 
        }
        ListNode newHead=head0.next; // new Head
        return newHead;
    }
}