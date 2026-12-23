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
		for(int j=0;j<t;j++){
		    int n=sc.nextInt();
		    String s=sc.next();
		    int score=0;
		    for(int i=0;i<n;i++){
		        if(s.charAt(i)=='1'){
		            if(i>0 && s.charAt(i-1)=='1'){
		                score+=2;
		            }else{
		                score+=1;
		            }
		        }
		    }
		    System.out.println(score);
		}

	}
}
