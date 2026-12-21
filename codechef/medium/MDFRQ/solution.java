import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc=new Scanner(System.in);
	int t=sc.nextInt();
	while(t-->0){
	    int n=sc.nextInt();
	    int[] freq=new int[11];
	    for(int i=0;i<n;i++){
	        int x=sc.nextInt();
	        freq[x]++;
	    }
	    int[] count=new int[n+1];
	    for(int i=1;i<=10;i++){
	        if(freq[i]>0){
	            count[freq[i]]++;
	        }
	    }
	    int max=0;
	    int ans=0;
	    for(int i=1;i<=n;i++){
	        if(count[i]>max){
	            max=count[i];
	            ans=i;
	        }
	    }
	    System.out.println(ans);
	}

	}
}
