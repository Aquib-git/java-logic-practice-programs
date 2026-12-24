package com.LogicalQuestions;


import java.util.Scanner;

/**
 * Reverses the digits of an integer read from the console.
 * <p>
 * Algorithm: repeatedly take the last digit with {@code num % 10}, append it to
 * {@code rev} with {@code rev * 10 + digit}, then drop it with {@code num / 10},
 * until {@code num} becomes 0. Runs in O(number of digits).
 * <p>
 * Example: input {@code 12345} -> output {@code Reversed Number54321}.
 * Trailing zeros are lost ({@code 1200} -> {@code 21}); negative input keeps
 * its sign ({@code -123} -> {@code -321}).
 */
public class ReverseNumber {

	
	public static void main(String arg[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number");
		
		int num =sc.nextInt();
		
		
		int rev=0;
		
		
		while(num!=0)
			
			{
			
			rev=rev*10+(num%10);//0*10+12345%10 =>0+5=5(modulus will return last digit)
			//next 5*10+1234%10 =>50+4=54;
			
			num=num/10;
			
			
		}
		
		System.out.println("Reversed Number"+rev);
		
	}
	
	
	
}
