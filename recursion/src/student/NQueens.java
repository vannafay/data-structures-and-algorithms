package student;

import java.util.Scanner;

public class NQueens
{
	//start with an empty array
	private static int[] queens; 

	//boolean helper method to check if a queen is in a valid spot 
	public static boolean isValid(int k)
	{
		// queen[k] - where we are currently checking
		// queen[i] - previous queen placement! 
		// (k-i) : how far apart they are, when checking diagnal, cant be right beside each other
		for(int i = 0; i < k; i++)
		{
			//check coloums are not the same 
			//this makes sure that two nums side each others are not the same
			if(queens[i] == queens[k])
			{
				return false;
			}
			//make sure the diagonals are not the same 
			//checks that it is not diagonally above it (one apart)
			else if(queens[i] == queens[k] + (k - i)) 
			{
				return false;
			}
			//checks that it is not diagonally below it (one apart)
			else if(queens[i] == queens[k] - (k - i))
			{
				return false;
			}
		}
		//if we get past all of that -> return true 
		return true;
	}

	/**
	 * empty array of size n
	 * solve (k) 
	 * base case -> k = n, return how many solutions
	 */
	public static int solve(int N)
	{
		//make array the size user wants 
		queens = new int[N];
		//start with 0, work up!
		return solve(0, N);
	}

	//private version - to be used in recurssive call 
	private static int solve(int k, int N)
	{
		//base case! 
		if(k == N)
		{
			return 1;
		}
		
		//need to count the num of correct solutions 
		int solutions = 0;

		//loop through every single row 
		for (int i = 0; i <= N - 1; i++)
		{
			//indexing through the row 
			queens[k] = i;
			//check if that is a valid place to put the queen - if it is...
			if(isValid(k))
			{
				//increment solutions and then recursive call
				solutions += solve(k+1, N);
			}
		}
		//return num of solutions 
		return solutions;
	}
	
	//built driver - should work? 
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the number of Queens: ");
		int a = solve(scan.nextInt());
		System.out.printf("The number of valid arrangments is %d\n", a);
	}
}
