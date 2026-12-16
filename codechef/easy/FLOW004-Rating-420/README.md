# FLOW004 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### First and Last Digit

Given an integer **N** . Write a program to obtain the sum of the first and last digits of this number.

### Input Format

The first line contains an integer **T**, the total number of test cases. Then follow **T** lines, each line contains an integer **N**.

### Output Format

For each test case, display the sum of first and last digits of **N** in a new line.

### Constraints
- $1 \leq T \leq 1000$
- $1 \leq N \leq 1000000$
### Sample 1:
Input
Output
```
3 
1234
124894
242323

```
```
5
5
5
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T11:52:30.877Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=0;i<t;i++){
		    int sum=0;
		    int n=sc.nextInt();
		    int first=n;
		    while(first>=10){
		        first=first/10;
		    }
		    int last_digit=n%10;
		    System.out.println(first+last_digit);
		    
		    
		   
		    
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FLOW004)