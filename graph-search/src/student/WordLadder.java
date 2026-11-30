package student;

import java.util.*;
import java.io.*;

public class WordLadder
{
	public static List<String> solve(String dictfile, String start, String end)
	{
		//hashmap! to hold "visited" and pointers
		HashMap<String, String> map = new HashMap<>();

		try
		{
			File dict = new File(dictfile);
			Scanner scan = new Scanner(dict);
			while (scan.hasNext())
			{
				// add scan.next() to the collection of words
				String nextWord = scan.next();
				//get word from scanner and add it to hash - set as null = not visited
				//populating the hash with all the dictionary 
				map.put(nextWord, null);
			}
			
			scan.close();
		}
		catch (IOException e)
		{
			return null;
		}

		//first need to make sure both words are in the dictionary
		if(map.containsKey(start) == false || map.containsKey(end) == false)
		{
			System.out.println("Please enter valid words");
			return null;
		}
		//create queue to store words 
		Queue<String> queue = new LinkedList<>();
		//need to start the queue at the start word
		queue.add(start);
		//need to mark it as visited on map!
		map.put(start, ""); //no pred rn - empty 

		//start out bredth-first-search, go through queue
		while(queue.isEmpty() == false)
		{
			//working with latest word (start w/ start)
			String curr = queue.remove();

			//done when curr = end word
			if(curr.equals(end))
			{
				return outputBuilder(map, start, end);
			}

			//need to find next word 
			//code from spellchecker lab for this process 
			for(int i = 0; i < curr.length(); i++)
			{
				for(char x = 'a'; x <= 'z'; x++)
				{
					StringBuilder string = new StringBuilder(curr);
					string.setCharAt(i, x);
					//'next' = word with swapped chars - need to check it noe
					String next = string.toString();

					//check is words is valid for us after we swapped letters
					//check in dictionaty and not visited 
					if(map.containsKey(next) && map.get(next) == null)
					{
						//add to map & store its pred!!
						map.put(next, curr);
						//add to queue!
						queue.add(next);
					}
				}
			}
		}
		return null;
	}

	//helper methood -> helps form output - need an arraylist 
	private static List<String> outputBuilder(HashMap<String, String> map, String start, String end)
	{
		//will be the output -> need to add accepted strings to it
		ArrayList<String> output = new ArrayList<>();
		//start at end, insert before it (we know what we need to end on)
		String cur = end;
		//check that the word was visited = not null to add to oputput
		while(cur != null && !cur.equals(""))
		{
			//add to beginning, (before end word)
			output.add(0, cur);
			//move shit along
			cur = map.get(cur); //check hash for next word
		}
		//return list of visited words 
		return output;
	}

	// call this with 1 command line argument
	// args[0] should be the relative path to "dictionary4.txt"
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the start word: ");
		String start = scan.next();
		System.out.print("Enter the end word: ");
		String end = scan.next();

		List<String> solution = solve(args[0], start, end);
		if (solution == null)
			System.out.println("Impossible!");
		else
		{
			System.out.println("Possible!\n");
			for (String word : solution)
				System.out.println(word);
		}
	}
}