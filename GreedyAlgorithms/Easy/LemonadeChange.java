package GreedyAlgorithms.Easy;

/*

Each lemonade at a booth sells for $5. Consumers are lining up to place individual orders, following the billing order. 
Every consumer will purchase a single lemonade and may pay with a $5, $10, or $20 bill. 
Each customer must receive the appropriate change so that the net transaction is $5. Initially, there is no change available.
Determine if it is possible to provide the correct change to every customer. Return true if the correct change can be given to every customer, and false otherwise.
Given an integer array bills, where bills[i] is the bill the ith customer pays, return true if the correct change can be given to every customer, and false otherwise.

Example 1:
Input : bills = [5, 5, 10, 5, 20]
Output : true
Explanation : Initially we have $0 available for change.
From first two customers, we will collect two $5 bills in order. After the first two customers we have two $5 bills available with us for change.
From the third customer , we collect bill of $10 and give back $5. After third customer we have one $5 and one $10 bill available with us for change.
From fourth customer , we collect $5 bill. After fourth customer we have two $5 and one $10 bills available with us for change if required.
From fifth customer , we collect bill of $20 and give back $15 (one $10 + one $5 bill).
Since all the customers did receive the change correctly , so we return true.

Example 2:
Input : bills = [5, 5, 10, 10, 20]
Output : false
Explanation : From first two customers, we will collect two $5 bills in order. After the first two customers we have two $5 bills available with us for change.
From third customer , we collect $10 and give back $5. After the third customer we have one $5 and one $10 bill available with us for change.
From fourth customer , we collect $10 and give back $5. After the fourth customer we have two $10 bill available with us for change.
From fifth customer , we collect $20 , we cannot give the $15 change as we have two $10 bills.
Since all the customers did not receive the change correctly , the we return false.


Constraints:
1 <= bills.length <= 105
bills[i] = {5 , 10 , 20}

EASY
*/

class Solution 
{
    public boolean lemonadeChange(int[] bills) 
    {
        if(bills[0]!=5) // in the start we have no change so other than 5 is a false
        {
            return false;
        }
        int fives=0; // notes of five
        int tens=0; // notes of ten
        int twentys=0; // notes of twenty
        for(int i=0;i<bills.length;i++) // traverses the entire orders
        {
            if(bills[i]==5) // if the bill is of 5
            {
                fives++; // adds five (no exchange needed)
            }
            else if(bills[i]==10)  // if the bill is of 10
            {
                tens++; // adds ten
                if(fives>0) // if atleast one five note is in the purse
                {
                    fives--; // releases a five note
                }
                else
                {
                    return false;
                }
            }
            else  // if the bill is of 20
            {
                twentys++; // adds twenty
                if(fives>0 && tens>0) // if atleast one five note and 1 ten note is in the purse
                {
                    fives--; // releases a five note
                    tens--; // releases a ten note
                }
                else if(fives>=3)  // or if atleast three five notes is in the purse
                {
                    fives=fives-3; // releases 3 five notes
                }
                else
                {
                    return false;

                }
            }
        }
        return true;
    }
}

class Solution2
{
    public boolean lemonadeChange(int[] bills) 
    {
        if(bills[0]!=5) // in the start we have no change so other than 5 is a false
        {
            return false;
        }
        int fives=0; // notes of five
        int tens=0; // notes of ten
        for(int i=0;i<bills.length;i++) // traverses the entire orders
        {
            if(bills[i]==5) // if the bill is of 5
            {
                fives++; // adds five (no exchange needed)
            }
            else if(bills[i]==10)  // if the bill is of 10
            {
                tens++; // adds ten
                if(fives>0) // if atleast one five note is in the purse
                {
                    fives--; // releases a five note
                }
                else
                {
                    return false;
                }
            }
            else  // if the bill is of 20
            {
                if(fives>0 && tens>0) // if atleast one five note and 1 ten note is in the purse
                {
                    fives--; // releases a five note
                    tens--; // releases a ten note
                }
                else if(fives>=3)  // or if atleast three five notes is in the purse
                {
                    fives=fives-3; // releases 3 five notes
                }
                else
                {
                    return false;

                }
            }
        }
        return true;
    }
}