# WATERREQ - Rating 351

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Water Requirement

Finally, after purchasing a water cooler during the April long challenge, Chef noticed that his water cooler requires $2$ liters of water to cool for  **one**  hour.

How much water (in liters) would be required by the cooler to cool for $N$ hours?

### Input Format
- The first line of input will contain an integer $T$ — the number of test cases. The description of $T$ test cases follows.
- The first and only line of each test case contains an integer $N$, as described in the problem statement.
### Output Format

For each test case, output the number of liters of water required by the water cooler to cool for $N$ hours.

### Constraints
- $1 \leq T \leq 1000$
- $1 \leq N \leq 1000$
### Sample 1:
Input
Output

```
2
1
2
```

```
2
4

```

### Explanation:

 **Test case $1$** : As mentioned in the problem statement, $2$ liters of water is required by the water cooler to cool for $1$ hour.

 **Test case $2$** : $4$ liters of water is required by the water cooler to cool for $2$ hours.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T11:51:21.498Z  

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
		    System.out.println(n*2);
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/WATERREQ)