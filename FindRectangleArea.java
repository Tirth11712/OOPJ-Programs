 class Rectangle{
		double width,height;

	Rectangle() 
	{
		this.width = 1;
		this.height = 1;
	}

	Rectangle(double width, double height)
	{
		this.width = width;
		this.height = height;
	}
	
	double getArea()
    	{
   	     return width * height;
   	 }

    	double getPerimeter()
    	{
       		return 2 * (width + height);
    	}	
	
}
	public class FindRectangleArea{
	
   		 public static void main(String arg[])
    {
        Rectangle rect = new Rectangle(11, 5);
        
        System.out.println("Length = " + rect.width);
        System.out.println("Breadth = " + rect.height);
        System.out.println("Area = " + rect.getArea());
        System.out.println("Perimeter = " + rect.getPerimeter());
    
    }
}