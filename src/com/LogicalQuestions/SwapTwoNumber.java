package com.LogicalQuestions;

/**
 * Swaps two integers, showing several techniques (only Logic 5 is active; the
 * others are commented out for reference).
 * <ul>
 *   <li>Logic 1: temporary variable.</li>
 *   <li>Logic 2: addition/subtraction ({@code a=a+b; b=a-b; a=a-b}) - may overflow for large values.</li>
 *   <li>Logic 3: multiplication/division - overflows easily and fails if either value is 0.</li>
 *   <li>Logic 4: XOR ({@code a^=b; b^=a; a^=b}) - no overflow, works for any ints.</li>
 *   <li>Logic 5: one-liner {@code b = a + b - (a = b)}: Java evaluates left to right, so
 *       {@code a + b} uses the old a (10+20=30), then {@code (a = b)} sets a=20 and yields 20,
 *       giving b = 30 - 20 = 10.</li>
 * </ul>
 * Example output: {@code Before swapping values a=10 b=20} then {@code After swapping values a=20 b=10}.
 */
public class SwapTwoNumber {

	/**
	 * @param arg command-line arguments (unused)
	 */
	public static void main (String arg[]){
		
		int a=10,  b=20;
		
		System.out.println("Before swapping values a= \t" +a+ "\tb=" +b);
		
		
		/*
		 * int t =a;
		 * 
		 * a=b;
		 * 
		 * b=t;
		 */
		
		
		//Logic 2 without using third variable add r subs
		
		
		/*
		 * a =a+b;//10+20=30
		 * 
		 * b=a-b;//30-20=10
		 * 
		 * a=a-b;//30-10=20
		 */		
		
		
		//Logic 3 without using third variable using mul n div
		
		/*
		 * a = a*b;//10*20=200
		 * 
		 * b=a/b;//200/20=10
		 * 
		 * a = a/b;//200/10=20
		 */		
		
		//Logic 4 without using third variable using XOR operator
		
		/*
		 * a =a^b;//10^0=30
		 * 
		 * b=a^b;//30^0=10
		 * 
		 * a=a^b;//30^10=20
		 */		
		
		//Logic 5 without using third variable using XOR operator
		
		b=a+b -(a=b);
		
		
		System.out.println("After swapping values a=\t" +a+ "\tb=" +b);
		
		
		
		
		
	}
}

	

	

	
