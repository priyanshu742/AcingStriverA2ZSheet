package GreedyAlgorithms.Easy;

import java.util.Arrays;

/*

You have n items; the i-th item has value val[i] and weight wt[i].
A knapsack can carry at most capacity units of weight.
You may take any fraction of an item (i.e. split items).
Return the maximum total value that can be placed in the knapsack, rounded to exactly 6 decimal places.

Example 1:
Input: val = [60,100,120], wt = [10,20,30], capacity = 50
Output: 240.000000
Explanation:
 • Take item 0 (w=10, v=60)
 • Take item 1 (w=20, v=100)
 • Take 2⁄3 of item 2 (w=20, v=80)
Total value = 60 + 100 + 80 = 240

Example 2:
Input: val = [60,100], wt = [10,20], capacity = 50
Output: 160.000000
Explanation: Both items fit entirely (total weight 30 ≤ 50).


Constraints:
1 ≤ n = val.length = wt.length ≤ 105
1 ≤ capacity ≤ 109
1 ≤ val[i], wt[i] ≤ 10 000

HARD
*/

class Solution
{
    public double fractionalKnapsack(int[] val, int[] wt, long cap) 
    {
        int n=val.length; // stores the total no. of items;
        int [][]pairs=new int[n][2]; // stores the pairs in (val,wt) format
        double totalValue=0; // stores the maximum value
        for(int i=0;i<n;i++) // makes pairs in (val,wt) format
        {
            pairs[i][0]=val[i]; // (val,...)
            pairs[i][1]=wt[i]; // (..,weight)
        }
        // comparator
        Arrays.sort(pairs,(a,b) -> // sort in descending order usiing val/weight ratios
        {
            double ratioA=(double)a[0]/a[1]; // ratio of first pair
            double ratioB=(double)b[0]/b[1]; // ratio of second pair
            return Double.compare(ratioB,ratioA); // b before a sorts in descending order
        });
        for(int i=0;i<n;i++) // traverses the entire pairs array (sorted in high to low val/weight ratio for maximum value) until capacity is full
        {
            int itemVal=pairs[i][0]; // value of current item
            int itemWeight=pairs[i][1]; // weight of current item
            if(cap-itemWeight>=0) // if the entire item can be added
            {
                totalValue=totalValue+itemVal; // adding the value
                cap=cap-itemWeight; // reducing the remaining capcity
            }
            else // if only fractional item can be added in the Knapsack
            {
                totalValue+=((double)itemVal/itemWeight)*cap; // calculating the effective value that can be added with the corresponding capacity
                break;
            }
        }
        return totalValue;
    }
}