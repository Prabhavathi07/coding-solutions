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
		    int x=sc.nextInt();
		    int y=sc.nextInt();
		    int res=x+y;
		    if(res==2 || res==3 || res==5|| res==7 || res==11){
		        System.out.println("Alice");
		    }
		    else{
		        System.out.println("Bob");
		    }
		}

	}
}
