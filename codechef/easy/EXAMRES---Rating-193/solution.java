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
		int t=a+b+c;
		if(a>=35 && b>=35 && c>=35 &&t>=120){
		    System.out.println("PASS");
		}
		else{
		    System.out.println("FAIL");
		}

	}
}
