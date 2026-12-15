# FLOW007 - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Reverse The Number

Given an Integer **N**, write a program to reverse it.

### Input

The first line contains an integer **T**, total number of testcases. Then follow **T** lines, each line contains an integer **N**.

### Output

For each test case, display the reverse of the given number **N**, in a new line.

### Constraints
- 1 **≤** **T** **≤** 1000
- 1 **≤** **N** **≤** 1000000
### Sample 1:
Input
Output
```
4
12345
31203
2123
2300
```
```
54321
30213
3212
32
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-15T16:32:33.545Z  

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
		    int n=sc.nextInt();
		    int p=n;
		    int r=0;
		    while(n!=0){
		        int temp=n%10;
		        r=r*10+temp;
		        n=n/10;
		    }
		  System.out.println(r);
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FLOW007)