import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int silver=0;
		if((a>=b && a<=c) ||(a>=c && a<=b)){
		    silver=a;
		}
		else if((b>=a && b<=c)||(b>=c && b<=a)){
		    silver=b;
		}
		else {
		    silver=c;
		}
		System.out.println(silver);

	}
}
