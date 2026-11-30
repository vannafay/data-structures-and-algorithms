package student;

import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * grace period of length k 
 * requuests are first come first serve 
 * n = total number of events 
 * 'r' = reservation request 
 * 't' = advances time event
 */
public class RunwayReservation
{
	private BST tree;
	private int grace;
	private int time; 

	public RunwayReservation(int grace)
	{
		this.tree = new BST();
		this.grace = grace;
		this.time = 0;
	}

	// return true if the reservation was made
	// return false if the reservation request was rejected
	public boolean requestReservation(Flight flight)
	{
		//flights before and after request - must have grace period 
		Node succ = tree.succ(flight.time);
		Node pred = tree.pred(flight.time);

		//flight after is too close
		if(succ != null && (succ.flight.time - grace < flight.time))
		{
			return false; //fails 
		}
		//flight before is too close
		if(pred != null && (pred.flight.time + grace > flight.time))
		{
			return false;
		}
		//if all requirments are passes - insert into tree;
		tree.insert(flight);
		return true;
	}

	public List<Flight> advanceTime(int t)
	{
		List<Flight> takeoff = new ArrayList<>();
		// add all flights that took off in this time to the list

		this.time = t; //updates time  
		Node nextOut = tree.min(); //next flight to leave - smallest in BST
		while(nextOut != null && nextOut.flight.time <= t) //flights are in the alloted time 
		{
			//add next flight to takeoff list
			takeoff.add(nextOut.flight);
			//delete flight nodfe from tree
			tree.delete(nextOut.flight.time);
			//reset min
			nextOut = tree.min();
		}

		return takeoff;
	}

	public int getCurrentTime()
	{
		return time;
	}

	private static void runFile(String filename) throws IOException
	{
		Scanner file = new Scanner(new File(filename));
		int n = file.nextInt(); // The total number of requests.
		int k = file.nextInt(); // Grace time between requests.

		RunwayReservation runway = new RunwayReservation(k);

		// Variables for getting the input.
		char cmd;
		int time;

		while (file.hasNext())
		{
			cmd = file.next().charAt(0);
			time = file.nextInt();

			if (cmd == 'r')
				// Flights contain flight name, flight number, source, and destination
				runway.requestReservation(new Flight(time, file.next(), file.next(), file.next(), file.next()));
			else
			{
				List<Flight> flights = runway.advanceTime(time);
				System.out.printf("Current time = %d units\n", runway.getCurrentTime());
				for (Flight f : flights) System.out.println(f);
			}	
			file.nextLine();
		}
		file.close();
	}

	public static void main(String[] args)
		throws IOException
	{
		runFile(args[0]);
	}

}
