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
