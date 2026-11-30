package student;

public class StringSet {
	private static class Node
	{
		public String key;
		public Node next;

		public Node(String key, Node next)
		{
			this.key = key;
			this.next = next;
		}
	}

	private Node[] table;
	private int size;

	public StringSet()
	{
		size = 0;
		table = new Node[100];
	}

	public void insert(String key)
	{
		//checking for duplicates 
		if(find(key) == true)
		{
			return;
		}
		//if we don't have enough room - need to resize 
		if(size >=  table.length)
		{
			//resize
			Node[] referenceTable = table;
			table = new Node[referenceTable.length * 2];
			size = 0;
			//traversing through 
			for(int j = 0; j < referenceTable.length; j++)
			{
				Node temp = referenceTable[j];
				while(temp != null)
				{
					int ii = hash(temp.key);
					table[ii] = new Node(temp.key, table[ii]);
					size++;
					temp = temp.next;
				}
			}
		}
		

		//inserting at head after making sure there are no duplicates
		//and there is plenty of length 
		int i = hash(key);
		table[i] = new Node(key, table[i]);
		size++;

	}

	public boolean find(String key)
	{
		int head = hash(key);
		for(Node i = table[head]; i != null; i = i.next)
		{
			if(i.key.equals(key))
			{
				return true;
			}
		}
		return false;
	}

	public void print()
	{
		for(Node head: table)
		{
			for(Node i = head; i != null; i = i.next)
			{
				System.out.println(i.key);
			}
		}
	}

	public int hash(String key)
	{
		//my prime 
		int x = 53;
		int hash = 0;
		for (int i = 0; i < key.length(); i++)
		{
			hash = (hash * x + key.charAt(i));
		}
		//moding so the hash is in the length of the table 
		int output = hash %  table.length;
		//cannot have a negative hash value -> makes it go to the correct place
		if(output < 0)
		{
			return output + table.length;
		}
		//output 
		return output;
	}
}
