import java.util.*;
public class Cramer{
	public static void main(String arr[]){
		
		int a,b,c,d,e,f;	
		Scanner sc=new Scanner(System.in);	
			
		System.out.println("Enter a,b,c,d,e,f");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		d=sc.nextInt();
		e=sc.nextInt();
		f=sc.nextInt();	
		
		int determinant=(a*d) - (b*c);
		
		if(determinant==0)
		{
			System.out.println("invalid");
		}else{
			int dx=(e*d) - (b*f);
			int dy=(a*f) - (c*e);
			
			int x=(dx/determinant);
			int y=(dy/determinant);
			
			System.out.print(x);
			System.out.print(y);	
		}
	}
}
		