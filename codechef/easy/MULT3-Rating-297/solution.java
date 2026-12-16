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
