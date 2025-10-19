package section0_before_debugging;

/**
 * File Name: Example3.java
 * Entity: Example3
 * Package: section0_before_debugging
 * Author: pranayramteke
 * Date: 19/10/25
 * Description: This Assignment Will Help You To Understand The Call Stack
 */

public class Example3
{
	public static int GetSum(int x, int y)
	{
		// 1. Log One Print Statement As : "Start Of GetSum() Method"
		
		// 2. Log One Print Statement To Print The Value Of A
		
		// 3. Log One Print Statement To Print The Value Of B
		
		// Operation
		int c = x + y;
		
		// 4. Log One Print Statement To Print The Value Of C
		
		// 2. Log One Print Statement As : "End Of GetSum() Method"
		return c;
	}
	
	public static void main(String[] args)
	{
		// Can You Log One Statement Here As : "Start Of Main Function"
		int a = 10;
		int b = 20;
		
		// Log One Print Statement Here As : "Main Function Call The GetSum() Function"
		
		// Operation
		int sum = GetSum(a,b);
		
		// Log The Value Sum After Getting Value
		
		// Can You Log One Print Statement Here As: "End Of Main Function"
	}
}
