package student;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class SpellChecker
{
	private static final String DICT_FILE = "dictionary.txt";
	private StringSet words;
	
	public SpellChecker()
	{
		words = new StringSet();
		File f = new File(DICT_FILE);
		Scanner scanner = null;
		try
		{
			scanner = new Scanner(f);
			while (scanner.hasNext())
			{
				String word = scanner.next();
				words.insert(word);
			}
			scanner.close();
			System.out.println("Loaded " + DICT_FILE);
		}
		catch (FileNotFoundException e)
		{
			System.out.println("Could not open file " + DICT_FILE);
			e.printStackTrace();
		}
	}

	public ArrayList<String> getSuggestions(String input)
	{
		ArrayList<String> suggestions = new ArrayList<>();

		//looping through each letter of the word 
		for(int i = 0; i < input.length(); i++)
		{
			//looping though the alphabet at each position 
			for(char x = 'a'; x <= 'z'; x++)
			{
				//creating new string, replacing with letter 
				StringBuilder string = new StringBuilder(input);
				string.setCharAt(i, x);
				String output = string.toString();

				//checking if letter is in the dictionary and not already added
				if(words.find(output))
				{
					if(!suggestions.contains(output))
					{
						//adding proposed output to output array 
						suggestions.add(output);
					}
				}
			}
		}
		return suggestions;
	}

	public static void main(String[] args)
	{
		SpellChecker checker = new SpellChecker();

		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter word: ");
		String word = scanner.next();
		scanner.close();

		if (checker.words.find(word))
			System.out.println(word + " is a valid word.");
		else
		{
			System.out.println("Could not find " + word);
			System.out.println("Consider the following alternatives...");
			for (String candidate : checker.getSuggestions(word))
				System.out.println(candidate);

			System.out.print("new String[]{");
			for (String candidate : checker.getSuggestions(word))
				System.out.print("\"" + candidate + "\", ");
			System.out.println("}");
		}
	}
}