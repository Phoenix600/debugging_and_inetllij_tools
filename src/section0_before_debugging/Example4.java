package section0_before_debugging;

/**
 * File Name: Example4.java
 * Entity: Example4
 * Package: section0_before_debugging
 * Author: pranayramteke
 * Date: 19/10/25
 * Description: This Assignment Will Help You To Identify Which Methods Are Being Called.
 * I would recommend to create your own stack diagram with the help of pen and paper.
 */

public class Example4
{
	public static void foo1()
	{
		int x = 10;
		int y = 12;
		foo2();
		int z = x + y;
		System.out.println("The Sum Is " + z);
	}
	
	public static void foo2()
	{
		int m = 12;
		int n = 18;
		int p = n - m;
		foo3();
		System.out.println("The Subtraction Is " + p);
	}
	
	public static void foo3()
	{
		int p = 10;
		int q = 12;
		int c = p * q;
		System.out.println("The Product Is " + c);
		foo4();
	}
	
	public static void foo4()
	{
		int h = 100;
		int j = 25;
		int k = h / j;
		System.out.println("The Subtraction Is " + k);
	}
	
	public static void main(String[] args)
	{
		// Add Log Statement As: "Start Of Main Method"
		
		foo1();
		
		// Add Log Statement As: "End Of Main Method"
	}
}
