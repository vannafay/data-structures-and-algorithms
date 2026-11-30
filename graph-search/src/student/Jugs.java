package student;

import java.util.*;

public class Jugs
{
	private static int A, B, C;
	private static boolean[][] visited;
	private static final int MAX_VALUE = 1000 + 1;

	//feilds to hold outputs 
	private static String output = "";
	private static List<String> outputList;

	public static String solve(int a, int b, int c)
	{
		A = a; B = b; C = c;
		visited = new boolean[MAX_VALUE][MAX_VALUE];
		// initialize output list
		outputList = new ArrayList<>();
		//reset output 
		output = "";
		//recurssive call to private method - start at 0,0 - both jugs being empty 
		//no transition yes, start state: 00
		if(dfsCheck(0, 0, ""))
		{
			//add result of all recursive calls
			for(int i = 0; i < outputList.size(); i++)
			{
				output += outputList.get(i);
			}
			//return it!
			return output;
		}

		// generate a solution string and return it
		return null;
	}

	/**
	 * a,b = CURRENT water in jugs 
	 * A,B = max capacity of jugs 
	 */
	private static boolean dfsCheck(int a, int b, String transition)
	{
		//need to make sure that a and b are in the correct range and not already seen
		if(a < 0 || a >= MAX_VALUE || b < 0 || b >= MAX_VALUE || visited[a][b])
		{
			// not a valid state
			return false;
		}

		//set visited to true if we call this ->
		visited[a][b] = true;

		//keep track of index - useful for backtracking
		int extraIndex = -1;
		//need to add transition to list, backtrackig logic -= stores what got us there
		if(transition.isEmpty() == false)
		{
			outputList.add(transition);
			//set the index correctly EVERY time 
			extraIndex = outputList.size() -1;
		}

		//set to true when a and b equal c
		if(a + b == C)
		{
			return true;
		}

		//making our recurssive cases a-f
		//a -> filling up jug a, big A for full
		if(dfsCheck(A, b, "A"))
		{
			return true;
		}
		//b -> filling up jub b, big B for full
		if(dfsCheck(a, B, "B"))
		{
			return true;
		}
		//c -> empty jug a, set to 0
		if(dfsCheck(0, b, "C"))
		{
			return true;
		}
		//d -> empty jug b, set to 0
		if(dfsCheck(a, 0, "D"))
		{
			return true;
		}
		// e -> pour jug a into b
		int pouredAmount = Math.min(a, B-b);
		if(dfsCheck(a - pouredAmount, b + pouredAmount, "E"))
		{
			return true;

		}
		// f -> pour jug a into b
		int pouredAmount2 = Math.min(b, A-a);
		if(dfsCheck(a + pouredAmount2, b - pouredAmount2, "F"))
		{
			return true;

		}
		return false;
	}


	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter A: ");
		A = scan.nextInt();
		System.out.print("Enter B: ");
		B = scan.nextInt();
		System.out.print("Enter C: ");
		C = scan.nextInt();

		String steps = solve(A, B, C);
		if (steps == null)
			System.out.println("Impossible!");
		else System.out.println("Possible: " + steps);
	}
}