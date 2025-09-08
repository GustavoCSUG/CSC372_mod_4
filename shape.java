package java5;

import java.util.ArrayList;
import java.util.List;

abstract class shape {
	public abstract double area();
	public abstract double perimeter();


public static class rectangle extends shape{
	private double length;
	private double width;
	
	public rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}
	
	@Override 
	public double area() {
		return length * width;
	}
	
	@Override
	public double perimeter() {
		return 2*(length * width);	
	}
	
	public String toString() {
		return "Rectangle Area: " + area() + "\nRectangle Perimeter: " + perimeter();
	}
}
	
public static class circle extends shape{
	private double radius;
		
	public circle(double radius) {
		this.radius = radius;
	}
		
	@Override 
	public double area() {
		return Math.PI * radius * radius;
	}
	
	@Override 
	public double perimeter() {
		return 2 * Math.PI * radius;
	}
		
		
	public String toString() {
		return "Circle Area: " + area() + "\nCircle Perimeter: " + perimeter();
	}
}

public static class triangle extends shape{
	private double side1;
	private double side2;
	private double side3;
	
	public triangle(double side1 ,double side2 ,double side3) 
	{
		this.side1 = side1;
		this.side2 = side2;
		this.side3 = side3;
	}
	
	@Override 
	public double area() {
		double semiPerimeter = (side1 + side2 + side3)/2;
		double triangleArea = Math.sqrt(semiPerimeter * (semiPerimeter - side1) *
                (semiPerimeter - side2) * (semiPerimeter - side3));
		return triangleArea;

	}
	
	@Override
	public double perimeter() {
		return side1 + side2 + side3;	
	}
	
	public String toString() {
		return "Tiangle Area: " + area() + "\nTriangle Perimeter: " + perimeter();
	}

}

class driverClass{
	public static void main(String[] args) {
		
		
		
		rectangle.rectangle rect = new rectangle.rectangle(10,10);
		triangle.triangle tri = new triangle.triangle(5,5,5);
		circle.circle cir = new circle.circle(5);
		
		
		List<Object> myList = new ArrayList<>();
		myList.add(rect);
		myList.add(tri);
		myList.add(cir);
		
		
		for (Object obj: myList)
			System.out.println(obj.toString());
	}
	
}
	

}
	
