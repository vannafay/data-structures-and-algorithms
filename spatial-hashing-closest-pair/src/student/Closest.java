package student;

import java.io.*;
import java.util.Scanner;

public class Closest
{

	//NODE class 
		private static class Node
		{
			double x;
			double y;
			Node next;
			//constructor 
			public Node(double x, double y, Node next)
			{
				this.x = x;
				this.y = y;
				this.next = next;
			}
		}

	public static double closest(String fn)
		throws IOException
	{
		File f = new File(fn);
		Scanner scan = new Scanner(f);

		//take each node that has x and y 
		//go through all points - hash spacially 
		//once all point in node array, go though every grid square in 2d array 
		//for every bucket in that square - check right, left, up down, 
		//dont compare to yourself

		//when funneling - need to scale it down by b 
		//b needs to be a variable around 1000
		//traverse though 2d and for each corrdinate in that square -> 9 checks 
		//possibly 9 helper methods - also need indecies that are valid 

		//grid 
		// 1  2  3 
		// 4  ME 5
		// 6  7  8 

		//creating 2D array with variavble b (change size?)
		int b = 1000;
		Node[][] grid = new Node[b][b];

		//holds smallest distance 
		double smallest_dist = 1000000;

		double square_size = smallest_dist / b;

		//hashing the grid -- putting all cords in right place 
		while(scan.hasNext())
		{
			//scanning all x and y coordinates 
			double x = scan.nextDouble();
			double y = scan.nextDouble();

			//hasing the coordinates 
			int hashx = (int)(x / square_size);
			int hashy = (int)(y /square_size);
			
			//creating hash table to hold all the hashed points 
			grid[hashx][hashy] = new Node(x, y, grid[hashx][hashy]);
		}

			//traversing through the grid - making comparisons at each swyare 
			for(int i = 0;i < grid.length; i++)
			{
				for(int j = 0; j < grid[i].length; j++)
				{
					//going through each set of cords in that square 
					for(Node head = grid[i][j]; head != null; head = head.next)
					{
						// check square one - [row-1][col-1]
						//check in-bounds 
						if(i - 1 >= 0 && j - 1 >= 0)
						{
							for(Node node = grid[i-1][j-1]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square two - [row-1][col]
						//check in-bounds 
						if(i - 1 >= 0 && j >= 0)
						{
							for(Node node = grid[i-1][j]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square three - [row-1][col+1]
						//check in-bounds 
						if(i - 1 >= 0 && j + 1 < b)
						{
							for(Node node = grid[i-1][j+1]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square four - [row][col-1]
						//check in-bounds 
						if(i >= 0 && j - 1 >= 0)
						{
							for(Node node = grid[i][j-1]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square ME - [row][col]
						//check in-bounds 
						if(i >= 0 && j >= 0)
						{
							for(Node node = grid[i][j]; node != null; node = node.next)
							{
								if(node != head)
								{
									double output = get_distance(head.x, head.y, node.x, node.y);
									if (output < smallest_dist)
									{
										smallest_dist = output;
									}
								}
							}
						}

						// check square five - [row][col+1]
						//check in-bounds 
						if(i >= 0 && j + 1 < b)
						{
							for(Node node = grid[i][j+1]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square six - [row+1][col-1]
						//check in-bounds 
						if(i + 1 < b && j - 1 >= 0)
						{
							for(Node node = grid[i+1][j-1]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square seven - [row+1][col]
						//check in-bounds 
						if(i + 1 < b && j >= 0)
						{
							for(Node node = grid[i+1][j]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}

						// check square eight - [row+1][col+1]
						//check in-bounds 
						if(i + 1 < b && j + 1 < b)
						{
							for(Node node = grid[i+1][j+1]; node != null; node = node.next)
							{
								double output = get_distance(head.x, head.y, node.x, node.y);
								if (output < smallest_dist)
								{
									smallest_dist = output;
								}
							}
						}
					}
				}
			}

		scan.close();
		return smallest_dist;
	}
	////helper method to calculate distance 
	public static double get_distance(double x1, double y1, double x2, double y2)
	{
		return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
	}

	public static void main(String[] args)
		throws IOException
	{
		System.out.println(closest("points.txt"));
	}
}