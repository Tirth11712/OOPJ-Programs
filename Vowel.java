import java.util.*;
public class Vowel{
	public static void main(String arr[]){
		
		char letter;
		Scanner sc=new Scanner(System.in);
		
		letter=sc.next().charAt(0);
		char alpha=Character.toLowerCase(letter);
	
   	if(alpha == 'a' || alpha == 'e' || alpha == 'i' || alpha == 'o' || alpha == 'u' )
		{
			System.out.println(alpha+" is a vowel");
		}else{
			System.out.println(alpha+" is a consonant");	
		}
	}
}