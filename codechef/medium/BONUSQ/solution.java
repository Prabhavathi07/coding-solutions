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
		while(t-->0){
		    int n=sc.nextInt();
		    int m=sc.nextInt();
		    int k=sc.nextInt();
		    String[] s=new String[n];
		    int[] score=new int[n];
		    for(int i=0;i<n;i++){
		        s[i]=sc.next();
		        for(int j=0;j<m;j++){
		            if(s[i].charAt(j)=='1'){
		                score[i]++;
		            }
		        }
		    }
		    int max=0;
		    for(int j=0;j<m;j++){
		        int c=0;
		        for(int i=0;i<n;i++){
		            int fs=score[i];
		            if(s[i].charAt(j)=='0'){
		                fs++;
		            }
		            if(fs>=k){
		                c++;
		            }
		        }
		        max=Math.max(max,c);
		    }
		    System.out.println(max);
		}

	}
}
