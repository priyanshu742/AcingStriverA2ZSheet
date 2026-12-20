
import java.util.HashMap;
import java.util.Map;

/*

Given the head of a special linked list of n nodes where each node contains an additional pointer called 'random' which can point to any node in the list or null.
Construct a deep copy of the linked list where,
n new nodes are created with corresponding values as original linked list.
The random pointers point to the corresponding new nodes as per their arrangement in the original list.
Return the head of the newly constructed linked list.

Note: For custom input, a n x 2 matrix is taken with each row having 2 values:[ val, random_index] where,
val: an integer representing ListNode.val
random_index: index of the node (0 - n-1) that the random pointer points to, otherwise -1.

Example 1:
Input: [[1, -1], [2, 0], [3, 4], [4, 1], [5, 2]]
Output: 1 2 3 4 5, true
Explanation: All the nodes in the new list have same corresponding values as original nodes.
All the random pointers point to their corresponding nodes in the new list.
'true' represents that the nodes and references were created new.

Example 2:
Input: [[5, -1], [3, -1], [2, 1], [1, 1]]
Output: 5 3 2 1, true
Explanation: All the nodes in the new list have same corresponding values as original nodes.
All the random pointers point to their corresponding nodes in the new list.
'true' represents that the nodes and references were created new.
[[5, -1], [3, -1], [2, -1], [1, -1]] will be incorrect, although it has the same values.


Constraints:
n == number of nodes in the linked list.
1 <= n <= 105
-104 <= ListNode.val <= 104
0 <= random_index < n or random_index == -1.

MEDIUM
*/

// Definition of singly linked list:
class ListNode 
{
    int val;
    ListNode next;
    ListNode random;
    ListNode() 
    {
        val = 0;
        next = null;
        random = null;
    }
    ListNode(int val) 
    {
        this.val = val;
        next = null;
        random = null;
    }
    ListNode(int val, ListNode next, ListNode random) 
    {
        this.val = val;
        this.next = next;
        this.random = random;
    }
}

class Solution1
{
    public ListNode copyRandomList(ListNode head) 
    {
        // brute
        ListNode temp=head; // iterator
        Map<ListNode,ListNode> hash=new HashMap<>(); //map to store all the originalNodes with their corresponding copyNodes
        while(temp!=null) // traverses the entire LL
        {
            ListNode copyNode=new ListNode(temp.val); // copyNode creation
            hash.put(temp,copyNode);  // storing all the originalNodes with their corresponding copyNodes
            temp=temp.next;
        }
        temp=head; // reinitialising
        while(temp!=null) // traverses the entire LL
        {
            ListNode copyNode=hash.get(temp);  // extracting copyNodes to the corresponding originalNode
            copyNode.next=hash.get(temp.next); // assigning the originalNode next pointer to copyNode next Pointer 
            copyNode.random=hash.get(temp.random);  // assigning the originalNode random pointer to copyNode random Pointer 
            temp=temp.next;
        }
        return hash.get(head); // passing the head of the deepCopyList
    }
}

class Solution2 
{
    public ListNode copyRandomList(ListNode head) 
    {
        // optimal
        ListNode temp=head; // iterator
        // 1.creating the copyNodes and inserting them in between the orignal LL
        while(temp!=null) // traverses the entire LL
        {
            ListNode copyNode=new ListNode(temp.val); // copyNode creation
            copyNode.next=temp.next; // connecting the copyNode to the original nextNode
            temp.next=copyNode; // connecting the originalNode to the copyNode
            temp=temp.next.next; // moving to the next originalNode
        }

        temp=head; // reinitialising
        //2. connecting the random pointers of the copyNode 
        while(temp!=null)  // traverses the entire LL
        {
            ListNode copyNode=temp.next; // copyNode
            if(temp.random!=null) // if the originalNode random pointer points to any another node except null
            {
                copyNode.random=temp.random.next; // copying the random pointer from the originalNode to the randomPoiner of copyNode 
            }
            else
            {
                copyNode.random=null;
            }
            temp=temp.next.next; // moving to the next originalNode
        }

        //3. disconnecting the deepCopyLL from the original LL
        temp=head; // reinitialising
        ListNode dummyHead=new ListNode(-1); // stores the head of the deepCopyLL
        ListNode current=dummyHead; // connector of deepCopyLL
        while(temp!=null) // traverses the entire LL
        {
            current.next=temp.next; // connecting the copyNode to the next copyNode
            temp.next=temp.next.next; // connecting the original LL to the  nextNode of the original LL
            current=current.next; // moving to the nextNode of deepCopyLL
            temp=temp.next; // moving to the nextNode of original LL
        }
        return dummyHead.next;

    }
}

class Solution3 
{
    public ListNode copyRandomList(ListNode head) 
    {
        // optimal
        // 1.creating the copyNodes and inserting them in between the orignal LL
        insertCopyNodesInBetween(head);
        //2. connecting the random pointers of the copyNode 
        connectRandomPointers(head);
        //3. disconnecting the deepCopyLL from the original LL
        return getDeepCopyList(head);
    }
    
    public void insertCopyNodesInBetween(ListNode head) 
    {
        // 1.creating the copyNodes and inserting them in between the orignal LL
        ListNode temp=head; // iterator
        while(temp!=null) // traverses the entire LL
        {
            ListNode nextNode=temp.next; // original nextNode
            ListNode copyNode=new ListNode(temp.val); // copyNode creation
            copyNode.next=nextNode; // connecting the copyNode to the original nextNode
            temp.next=copyNode; // connecting the originalNode to the copyNode
            temp=nextNode; // moving to the next originalNode
        }
    }
    public void connectRandomPointers(ListNode head) 
    {
        //2. connecting the random pointers of the copyNode 
        ListNode temp=head; // iterator
        while(temp!=null)  // traverses the entire LL
        {
            ListNode copyNode=temp.next; // copyNode
            if(temp.random!=null) // if the originalNode random pointer points to any another node except null
            {
                copyNode.random=temp.random.next; // copying the random pointer from the originalNode to the randomPoiner of copyNode 
            }
            else
            {
                copyNode.random=null;
            }
            temp=temp.next.next; // moving to the next originalNode
        }
    }
    public ListNode getDeepCopyList(ListNode head) 
    {
        //3. disconnecting the deepCopyLL from the original LL
        ListNode temp=head; // iterator
        ListNode dummyHead=new ListNode(-1); // stores the head of the deepCopyLL
        ListNode current=dummyHead; // connector of deepCopyLL
        while(temp!=null) // traverses the entire LL
        {
            current.next=temp.next; // connecting the copyNode to the next copyNode
            temp.next=temp.next.next; // connecting the original LL to the  nextNode of the original LL
            current=current.next; // moving to the nextNode of deepCopyLL
            temp=temp.next; // moving to the nextNode of original LL
        }
        return dummyHead.next;
    }
}