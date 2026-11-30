package student;

public class BinaryHeap
{
	private int[] heap;
	private int size;

	public BinaryHeap()
	{
		heap = new int[10];
		size = 0;
	}

	//place new element at A[n+1] then sift-up(n+1), increment size
	//*keep resize in mind when heap is full
	public void insert(int k)
	{
		//resize if not enough room! 
		if (size == heap.length)
		{
			int[] tempArray = new int[heap.length * 2];
			for(int i = 0; i < size; i++)
			{
				tempArray[i] = heap[i];
			}
			heap = tempArray;

		}
		heap[size] = k; //inseting at last element
		sift_up(size); //sifting up to it
		size++; //incrementing size 

	}

	//swap A[n] and A[1], then decrement size, sift down(1)
	public int remove_min()
	{
		// check empty heap 
		if(size == 0)
		{
			return -1;
		}
		int min = heap[0]; //store min
		heap[0] = heap[size - 1]; //swapping a[n] and a[1]
		size--; //decrementing
		sift_down(0); //shifting down
		return min; //return root! 

	}

	//just return smallest value, root = A[0]
	public int find_min()
	{
		//if no min -> return -1
		if (size == 0)
		{
			return -1;
		}
		//root = min! 
		return heap[0];
	}

	//returns size 
	public int size()
	{
		return size; //return private var 
	}

	/**
	 * parent = (i-1)/2
	 * repeatedly swap element A[i] with it patent as long as a[i] violates the
	 * heap propery with respect to its parent 
	 * use recurssion - need to make sure parent is small than you (if paarent > child -> help violation!)
	 * == need to swap 
	 */
	private void sift_up(int i) //done recursivly 
	{
		if(i == 0)
		{
			return; //the root is already in the right place
		}
		
		int parent = (i-1)/2; //parent of i in the array
		if(heap[parent] > heap[i]) //checks for vialotaion of heap property 
		{
			//swapping alg! 
			int swapTemp = heap[parent];
			heap[parent] = heap[i];
			heap[i] = swapTemp;
			//recurse if still violates!!
			sift_up(parent);
		}

	}

	/**
	 * as long as A[i] violates the heap property with one of its children, swap 
	 * A[i] with its smalles child 
	 * if child > parent - violates heap, need to swap with the smallest child 
	 * left child = 2i + 1
	 * right child = 2i + 2
	 */
	private void sift_down(int i) //done recursivly 
	{
		//right and left children
		int leftChild = (2*i) + 1;
		int rightChild = (2*i) + 2;

		if(leftChild >= size)
		{
			return; //no children! no heap vialotions
		}
		//try to figure out smaller child - will need when swap
		//start with left (makes sense logically) then check 
		int smallerChild = leftChild;
		//check if need to switch to rightChild
		if(heap[rightChild] < heap[leftChild])
		{
			smallerChild = rightChild;
		}
		//now if vialations - do some swapping repatedly 
		if(heap[i] > heap[smallerChild]) //if element is greater than its child
		{	
			//swapping alg! 
			int swapTemp = heap[i];
			heap[i] = heap[smallerChild];
			heap[smallerChild] = swapTemp;
			//recurse if still violates!!
			sift_down(smallerChild);
		}
	}
}
