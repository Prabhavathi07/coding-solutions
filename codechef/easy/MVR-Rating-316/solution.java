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
		int x=sc.nextInt();
		int y=sc.nextInt();
		int m=2*a+1*b;
		int r=x*2+1*y;
		if(r==m){
		    System.out.println("Equal");
		}
		else if(m>r){
		    System.out.println("Messi");
		}
		else{
		    System.out.println("Ronaldo");
		}
	}
}
