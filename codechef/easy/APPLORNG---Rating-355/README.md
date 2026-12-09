# APPLORNG - Rating 355

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Apples and Oranges

Bob has $X$ rupees and goes to a market. The cost of apples is Rs. $A$ per kg and the cost of oranges is Rs. $B$ per kg.

Determine whether he can buy at least $1$ kg each of apples and oranges.

### Input Format
- The first line of input will contain an integer $X$, the amount of money Bob has.
- The second line of input contains two space-separated integers $A$ and $B$, the cost per kg of apples and oranges respectively.
### Output Format

Print a single line containing `Yes` if Bob can buy the fruits and `No` otherwise.

You may print each character of the string in uppercase or lowercase (for example, the strings `yes`, `Yes`, `yEs`, and `YES` will all be treated as identical).

### Constraints
- $1 \leq X,A,B \leq 10^5$
### Subtasks
- Subtask 1 (100 points): Original constraints.
### Sample 1:
Input
Output

```
14 
2 2
```

```
Yes
```

### Explanation:

The cost of buying $1$ kg each of apple and orange is $2+2 = 4$. Since Bob has more than $4$ rupees, the answer will be `Yes`.

### Sample 2:
Input
Output

```
1 
1 1
```

```
No
```

### Explanation:

Bob can only buy either $1$ kg of apples or $1$ kg of oranges with $1$ rupee, hence the answer is `No`.

### Sample 3:
Input
Output

```
5
3 2

```

```
Yes
```

### Explanation:

The cost of buying $1$ kg each of apple and orange is $3+2 = 5$. Since Bob has exactly $5$ rupees, the answer will be `Yes`.

### Sample 4:
Input
Output

```
10000
5000 6000

```

```
No
```

### Explanation:

The cost of buying $1$ kg each of apple and orange is $5000+6000 = 11000$. Since Bob has only $10000$ rupees, the answer will be `No`.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T07:29:24.037Z  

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
		int a=sc.nextInt();
		int b=sc.nextInt();
		if(t>=a+b){
		    System.out.println("Yes");
		}
		else{
		    System.out.println("No");
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/APPLORNG)