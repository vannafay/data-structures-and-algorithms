package student;

public class BST
{
	private Node root;

	public BST()
	{
		this.root = null;	
	}

	//public wrapper for insert - call inner private
	public void insert(Flight flight) 
	{	
		root = insert(root, flight); //runs recursively!!
	}

	/**
	 * private method with two parameters - the recursive helper method
	 * flight = tree 
	 * flight.time = key - Need to make into a node 
	 */
	private Node insert(Node key, Flight flight)
	{
		//empty tree case 
		if(key == null)
		{
			return new Node(flight);
		}
		//key less than root - go left 
		if(flight.time < key.flight.time)
		{
			key.left = insert(key.left, flight);
		
		}//key greater than root - go right 
		else if (flight.time > key.flight.time)
		{
			key.right = insert(key.right, flight);
		}
		//return node -> output 
		return key;
	}

	/**
	 * if has left child -> pred = max(e.left)
	 * no left -> pred = first left ancestor as we walk from e to root
	 * can be iterative or recursive 
	 */
	public Node pred(int time)  
	{
		Node key = root;
		Node pred = null; //the pred so far

		//check if tree us empty
		if(root == null)
		{
			return null;
		}

		//walk the tree 
		while(key != null)
		{
			//if node is smaller than target, couls be pred? need to save it
			if(time > key.flight.time)
			{
				pred = key;
				key = key.right;
			} 
			else if (time <= key.flight.time) //node is too big to be pred, ned to move left  
			{
				key = key.left;
			}
		}
		return pred;
	}

	/**
	 * if has a right child -> pred = min(e.right)
	 * no right -> pred = first right ancestor as we walk from e to root
	 * can be iterative or recursive 
	 */
	public Node succ(int time)
	{
		Node key = root;
		Node succ = null; //the succ so far

		//check if tree us empty
		if(root == null)
		{
			return null;
		}
		//walk the tree 
		while(key != null)
		{
			//node is greater than target, could be a succ, move left 
			if(time < key.flight.time)
			{
				succ = key;
				key = key.left;
			} 
			else if(time >= key.flight.time) //node is too small, need to find bigger  
			{
				key = key.right;
			}
		}
		return succ;
	}

	//start at root - walk down left spine 
	public Node min()
	{
		if(root == null) //tree is empty 
		{
			return null;
		}
		Node min = root; //min so far
		while(min.left != null) //walking down the left spine !
		{
			min = min.left;
		}
		return min;
	}

	//start at root - walk down right spine 
	public Node max()
	{
		if(root == null) //tree is empty
		{
			return null;
		}
		Node max = root; //max so far 
		while(max.right != null) //walking down right spine
		{
			max = max.right;
		}
		return max;
	}

	//find and then three edege cases 
	//public wraper - like insert 
	public void delete(int time) //recursivly 
	{	
		root = delete(root, time);
	}

	//private class for the recurssive call 
	private Node delete(Node key, int time)
	{
		//tree is empty
		if (key == null)
		{
			return null;
		}

		//finding the key within the tree so we can delete - searching
		if(time < key.flight.time) 
		{
			key.left = delete(key.left, time);
		} else if (time > key.flight.time)
		{
			key.right = delete(key.right, time);
		}

		//found key, now need to handel the cases
		//case a - key is a leaf (no children)
		else if(key.left == null && key.right == null)
		{
			return null;
		}
		//case b - key has one child y - return y
		else if(key.left == null)
		{
			return key.right; //only has right child 
		}
		else if(key.right == null)
		{
			return key.left; //omly had a left child 
		}
		//case c - key has two children 
		//node s = succ(x), copy s to key, delete value of s from key's right subtree 
		else 
		{
			Node s = succ(key.flight.time);
			key.flight = s.flight;
			key.right = delete(key.right, s.flight.time);
		}
		return key;
	}

}