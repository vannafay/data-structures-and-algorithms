package student;

import java.util.Scanner;
import java.io.*;

public class MedianFinder
{

	private BinaryHeap large; //second half of data set: min-heap
	private BinaryHeap small; //"max-heap" or inverse of min


	public MedianFinder()
	{
		//normal set-up
		large = new BinaryHeap();
		small = new BinaryHeap();
	}

	public void insert(int v)
	{
		//need to figure out witch heap to insert into
		//go to large <- 
		if(v > large.find_min())
		{
			large.insert(v);
		}
		else //if greater than min -put negative in small
		{
			small.insert(-v);
		}

		//rebalance if more than 2 diff in length 
		//large is too big -> move item to small
		if(large.size() - small.size() >= 2)
		{
			int extraItem = large.remove_min();
			small.insert(-extraItem);
		}
		//small is too big -> move item to large 
		else if(small.size() - large.size() >= 2)
		{
			int extraItem = -(small.remove_min());
			large.insert(extraItem);
		}
	}

	/**
	 * median = max of small or min of large 
	 */
	public int getMedian()
	{
		//if the heaps are uneven - one of them holds the median
		if(large.size() > small.size())
		{
			//min of the large
			return large.find_min();
		}
		else if (small.size() > large.size())
		{
			//max of small -- the inverse(neg) of the min
			return -(small.find_min());
		}
		else
		//if they are equal - need to average the 
		// min of large with the max if small
		{
			int min = large.find_min();
			int max = -(small.find_min());
			return (min + max) / 2;
		}
	}

	public static void runFile(String filename)
		throws IOException
	{
		MedianFinder mfinder = new MedianFinder();
		Scanner scan = new Scanner(new File(filename));

		while (scan.hasNext())
		{
			char command = scan.next().charAt(0);
			if (command == 'i')
				mfinder.insert(scan.nextInt());
			else if (command == 'q')
				System.out.println(mfinder.getMedian());
			else break;
		}
		scan.close();
	}

	public static void main(String[] args)
		throws IOException
	{
		runFile(args[0]);
	}
}
