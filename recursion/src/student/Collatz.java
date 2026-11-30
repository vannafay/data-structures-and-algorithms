package student;

import java.util.Scanner;
import java.util.HashMap;

public class Collatz
{
	//creating hash map to store things we have seen already 
	//long -> what we pass it, int -> the length I return 
	private static HashMap<Long, Integer> map = new HashMap<>();

	public static int collatzLength(long x)
	{
		//var to hold the length 
		int length;

		//base case! if x ==1 
		if(x == 1)
		{
			return 1; //halting 
		}
		//check if x is already in map - if it is -> return 
		if(map.get(x) != null)
		{
			return map.get(x);
		} 

		//check if even 
		if (x % 2 == 0)
		{
			//increment length, then start process again with num cut in half 
			length = 1 + collatzLength(x/2);
		}
		else //num is odd 
		{
			length = 1 + collatzLength(3 * x + 1);
		}

		//store the result 
		map.put(x, length);

		//return the collatz length 
		return length;

	}

	public static long longestInRange(long a, long b)
	{
		//var for length of the num with longest collatz 
		int greatestLength = 0;

		//var to intitialze the greatest num value, must start at lowest in range!
		long greatestNum = a; 

		//check through the whole range 
		for(long i = a; i <= b; i++)
		{
			//find the length for each i
			int curr = collatzLength(i);
			//simple check for greatest in length 
			if(curr > greatestLength)
			{
				greatestLength = curr;
				greatestNum = i;
			}
		}
		//return num with greatest length
		return greatestNum;
	}
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the range: ");
		long a = scan.nextLong();
		long b = scan.nextLong();
		long best = longestInRange(a, b);
		int n = collatzLength(best);
		System.out.printf("The number with the greatest Collatz length in this range: %d\n", best);
		System.out.printf("The Collatz length of %d is %d\n", best, n);
	}
}
