import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=0;i<t;i++){
		    int l=sc.nextInt();
		    int r=sc.nextInt();
		    int c=0;
		    for(int j=l;j<=r;j++){
		        int lastdigit=j%10;
		        if(lastdigit==2 || lastdigit==3 || lastdigit==9){
		            c++;
		        }
		    }
		    System.out.println(c);
		}

	}
}