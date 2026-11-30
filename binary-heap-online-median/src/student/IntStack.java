package student;

public class IntStack
{
	// declare your private fields here
	//creating my Node class to be able to make my Linked List 
	public static class Node
	{
		public int data;
		public Node next;

		public Node(int data)
		{
			this.data = data;
			this.next = null;
		}
	}
	//pointer to head 
	private Node head;
	/**
	 * Create an empty stack.
	 */
	public IntStack()
	{
		head = null;
	}

	/** 
	 * Pushes an item onto the top of this stack.
	 * @param x
	 */
	public void push(int x)
	{
		Node newNode = new Node(x);
		newNode.next = head;
		head = newNode;
	}
	
	/** 
	 * Removes the object at the top of this stack and returns that object as the value of this function.
	 * @return int The value removed from the stack. If empty, returns -1
	 */
	public int pop()
	{
		if (head == null)
		{
			return -1;
		}
		int output = head.data;
		head = head.next;
		return output;
	}


	public int peek()
	{
		if (head == null)
		{
			return -1;
		}
		return head.data;
	}
}