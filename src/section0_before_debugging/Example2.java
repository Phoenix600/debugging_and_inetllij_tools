package section0_before_debugging;

import java.lang.instrument.Instrumentation;

/**
 * File Name: Example2.java
 * Entity: Example2
 * Package: section0_before_debugging
 * Author: pranayramteke
 * Date: 19/10/25
 * Description: This Assignment Will Help You To Understand Why We Need To Keep Track Of Variables And How Methods Are Called And Executes
 */

public class Example2
{
	
	public static void foo1()
	{
		// Can You Log One Statement Here As : "Start Of Foo1 Function"
		
		System.out.println("Want To Learn Java Join S2P.");
		System.out.println("Learn Java Like You Mean It.");
		
		// Can You Log One Print Statement Here As: "End Of Foo1 Function"
	}
	
	public static void main(String[] args)
	{
		// 1. Can You Log One Statement Here As : "Start Of Main Function"
		
		int x = 100;
		
		// 2. Add One Log Statement To Print The Value Of X
		
		x = x + 900;
		
		// 3. Add One Log Statement To Print The Value Of x after performing operations.
		
		// 4. Calling Function Foo1
		// 5. Add One Log Statement To Print The Name Of Caller Method
		foo1();
		
		// 6. Can You Log One Print Statement Here As: "End Of Main Function"
		
	}
}

