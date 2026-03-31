import java.util.*; 

class Rectangle{
	int width=1,height=1;

	Rectangle(){
		System.out.println("width=" + width + "height=" + height);
	}

	Rectangle(int width,int height)
	{
		this.width=width;
		this.height=height;
	}
	
	void getArea(){
		System.out.println("Area of Rectangle="+(width * height));

	}
	
	void getperimeter()
	{
		System.out.println("Perimeter of Rectangle="+(2*(width + height)));
	}	
}
	public class AOR{
		public static void main(String args[])
	{
		Rectangle R1=new Rectangle();
		Rectangle R2=new Rectangle(5,10);

		R1.getArea();
		R1.getperimeter();
			
		R2.getArea();
		R2.getperimeter();
	}
}

