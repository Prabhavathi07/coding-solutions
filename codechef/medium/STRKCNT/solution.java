import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int q=sc.nextInt();
		while(q-->0){
		    int p=sc.nextInt();
		    int t=0,n=0;
		    int c=0;
		    for(int i=0;i<p;i++){
		        int x=sc.nextInt();
		        if(x>0){
		            c++;
		            t=Math.max(t,c);
		        }else{
		            c=0;
		        }
		    }
		    c=0;
		    for(int i=0;i<p;i++){
		        int x=sc.nextInt();
		        if(x>0){
		            c++;
		            n=Math.max(n,c);
		        }else{
		            c=0;
		        }
		    }
		    if(t>n){
		        System.out.println("TARA");
		    }
		    else if(n>t){
		        System.out.println("NEEL");
		    }
		    else{
		        System.out.println("DRAW");
		    }
		}

	}
}
