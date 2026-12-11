import java.util.ArrayList;
import java.util.List;

/*

Given the head of a singly linked list. Group all the nodes with odd indices followed by all the nodes with even indices and return the reordered list.
Consider the 1st node to have index 1 and so on. The relative order of the elements inside the odd and even group must remain the same as the given input.

Example 1:
Input: linkedList = [1, 2, 3, 4, 5]
Output: [1, 3, 5, 2, 4]
Explanation:
The nodes with odd indices are 1, 3, 5 and the ones with even indices are 2, 4.

Example 2:
Input: linkedList = [4, 3, 2, 1]
Output: [4, 2, 3, 1]
Explanation:
The nodes with odd indices are 4, 2 and the ones with even indices are 3, 1.


Constraints:
0 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 104

EASY
*/


// Definition of singly linked list:
class ListNode
{
    public int data;
    public ListNode next;
    ListNode() 
    { 
        data = 0; 
        next = null;
    }
    ListNode(int x) 
    { 
        data = x; 
        next = null; 
    }
    ListNode(int x, ListNode next) 
    { 
        data = x; 
        this.next = next; 
    }
}

class Solution1 
{
    public ListNode oddEvenList(ListNode head)
    {
        // brute
        if(head==null || head.next==null) // if the LL is empty or only has one element
        {
            return head;
        }
        ListNode dummyHead=new ListNode(0); // dumyHead of new LinkedList
        ListNode current=dummyHead; // new LL tail pointer
        ListNode temp=head; // traverser
        int count=0; //counts the index
        while(temp!=null) // traversing till the tail
        {
            count++;
            if(count%2!=0) //if the index is odd
            {
                ListNode newNode=new ListNode(temp.data);  // conncecting all the odd indices first
                current.next=newNode;
                current=current.next;
            }
            temp=temp.next;
        }
        count=0;
        temp=head; // points to beginning again
        while(temp!=null) // traversing till the tail
        {
            count++;
            if(count%2==0) //if the index is even
            {
                ListNode newNode=new ListNode(temp.data);  // conncecting all the even indices 
                current.next=newNode;
                current=current.next;
            }
            temp=temp.next;
        }
        return dummyHead.next; // returning the original head
    }
}

class Solution2 
{
    public ListNode oddEvenList(ListNode head) 
    {
        // better
        if(head==null || head.next==null) // if the LL is empty or only has one element
        {
            return head;
        }
        ListNode temp=head; // iterator at 1st index(odd index)
        List<Integer> arr=new ArrayList<>(); // stores all odd indices data first then even indices data
        while(temp!=null && temp.next!=null) // storing odd indices data first
        {
            arr.add(temp.data);
            temp=temp.next.next; // only traversing to odd indices
        }
        if(temp!=null) // if the last odd indice data is valid (not null)
        {
            arr.add(temp.data);
        }
        temp=head.next; // iterator at 2nd index(even index)
        while(temp!=null && temp.next!=null) // storing even indices data 
        {
            arr.add(temp.data);
            temp=temp.next.next; // only traversing to even indices
        }
        if(temp!=null) // if the last even indice data is valid (not null)
        {
            arr.add(temp.data);
        }
        temp=head; // iterator at the first index or beginning
        int index=0; 
        while(temp!=null) // replacing all the data with all data stored arr (odd indices data then even indices data)
        {
            temp.data=arr.get(index);
            temp=temp.next;
            index++;
        }
        return head;
    }
}

class Solution3 
{
    // optimal 
    public ListNode oddEvenList(ListNode head) 
    {
       if(head==null || head.next==null) // if the LL is empty or only has one element
       {
            return head;
       }
        ListNode odd=head; // points to 1st index (odd indices)
        ListNode even=head.next; // points to 2nd index (even indices)
        ListNode evenHead=head.next; // stores the head of evenChain
        while(even!=null && even.next!=null) // even pointer is always ahead  oddPointer and works correctly
        {
            odd.next=odd.next.next; //eg-  connecting 1st to 3rd index (odd to odd chaining)
            even.next=even.next.next;  // eg-  connecting 2nd to 4th index (even to even chaining)

            odd=odd.next; // traversing to the next odd index after connecting
            even=even.next;  // traversing to the next even index after connecting
        }
        odd.next=evenHead; // connecting the oddChain tail to evenHead
        return head;
    }
}