import java.util.*;
public class BMI{
	public static void main(String arr[]){
			
		int pound,inches;
		Scanner sc=new Scanner(System.in);
			
		System.out.println("Enter pound and inches=");
		pound=sc.nextInt();
		inches=sc.nextInt();

		double kg=(pound * 0.45359237);
		double m=(inches * 0.0254);
		
		double bmi=(kg / m*m);
		System.out.print(bmi);	
	
	}
}