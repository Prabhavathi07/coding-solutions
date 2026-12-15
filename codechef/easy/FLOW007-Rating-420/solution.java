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
