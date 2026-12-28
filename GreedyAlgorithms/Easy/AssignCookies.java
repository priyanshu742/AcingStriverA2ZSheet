package GreedyAlgorithms.Easy;

import java.util.Arrays;

/*

Consider a scenario where a teacher wants to distribute cookies to students, with each student receiving at most one cookie.
Given two arrays, student and cookie, 
the ith value in the Student array describes the minimum size of cookie that the ith student can be assigned. 
The jth value in the Cookie array represents the size of the jth cookie. 
If Cookie[j] >= Student[i], the jth cookie can be assigned to the ith student.
Maximize the number of students assigned with cookies and output the maximum number.

Example 1:
Input : student = [1, 2, 3] , cookie = [1, 1]
Output :1
Explanation : You have 3 students and 2 cookies.
The minimum size of cookies required for students are 1 , 2 ,3.
You have 2 cookies both of size 1, So you can assign the cookie only to student having minimum cookie size 1.
So your answer is 1.

Example 2:
Input : student = [1, 2] , cookie = [1, 2, 3]
Output : 2
Explanation : You have 2 students and 3 cookies.
The minimum size of cookies required for students are 1 , 2.
You have 3 cookies and their sizes are big enough to assign cookies to all students.
So your answer is 2.


Constraints:
1 <= student.length <= 3*104
0 <= cookie.length <= 3*104
1 <= student[i] , cookie[j] <= 231 - 1

EASY
*/

class Solution1 
{
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) 
    {
        // optimal
        Arrays.sort(Student); // sorts the Student greed
        Arrays.sort(Cookie); // sorts the cookie size
        int l=0; // pointer of student array
        int r=0; // pointer of cookie array
        int count=0; // counts the numbr of students satisfied
        while(l<Student.length && r<Cookie.length) // until either array is exhausted
        {
            if(Student[l]<=Cookie[r]) // if greed is satisfied by the corresponding cookie size
            {
                count++; 
                l++;  // moves to the next student
            }
            r++; // moves to the next cookie
        }
        return count;
    }
}

class Solution2
{
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) 
    {
        // optimal
        Arrays.sort(Student); // sorts the Student greed
        Arrays.sort(Cookie); // sorts the cookie size
        int l=0; // pointer of student array
        int r=0; // pointer of cookie array
        while(l<Student.length && r<Cookie.length) // until either array is exhausted
        {
            if(Student[l]<=Cookie[r]) // if greed is satisfied by the corresponding cookie size
            {
                l++;  // moves to the next student
            }
            r++; // moves to the next cookie
        }
        return l;
    }
}