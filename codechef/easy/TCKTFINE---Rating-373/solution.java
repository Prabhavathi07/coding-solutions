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
    int p=sc.nextInt();
    int q=sc.nextInt();
    int r=sc.nextInt();
    int m=q-r;
    System.out.println(m*p);
}
	}
}
