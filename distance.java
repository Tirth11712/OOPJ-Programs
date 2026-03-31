import java.util.*;
public class distance{
	public static void main(String arr[]){
		int distance;
		double result;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("enter distance=");
		distance=sc.nextInt();
		
		result=distance*3.28084;
		System.out.println("distance to feet=" +result);
	}
}
