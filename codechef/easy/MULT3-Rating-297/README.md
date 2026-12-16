# MULT3 - Rating 297

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Multiple of 3

Given a positive integer $N$, find the nearest multiple of $3$.

Multiples of $3$ are $\ldots -6, -3, 0, 3, 6, 9, 12, 15, \ldots$.

Formally, find $X$, the multiple of $3$ with minimum value of $|N - X|$.

It can be proven that the answer is always unique, i.e. $2$ different multiples of $3$ cannot be nearest at the same time.

### Input Format
- The only line of input contains a single integer $N$.
### Output Format

For each test case, output on a new line the nearest multiple of $3$.

### Constraints
- $1 \le N \le 10$
### Sample 1:
Input
Output
```
1

```
```
0

```
### Explanation:

The nearest multiple is $0$.

For example, $3$ is not the answer because $|1 - 0| = 1 < |1 - 3| = 2$.

### Sample 2:
Input
Output
```
5

```
```
6

```
### Explanation:

The nearest multiple of $3$ is $6$.

### Sample 3:
Input
Output
```
9

```
```
9

```
### Explanation:

$9$ is itself a multiple of $3$.

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T12:02:19.254Z  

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
if(t%3==1){
    System.out.println(t-1);
}
else if(t%3==2){
    System.out.println(t+1);
}
else{
    System.out.println(t);
}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MULT3)