package student;

/**
 * GAME PLAN:
 *  A BST
 */
public class Heights
{
    //create my own node class for BST - the usual
    static class Node
    {
        int key;
        Node left;
        Node right;

        Node(int key)
        {
            this.key = key;
        }
    }

    //inserting all the values into the three
    static Node insert(Node root, int key)
    {
        //base case!
        if(root == null)
        {
            return new Node(key);
        }
        //finding where to place it in tree
        //if less than root, place to the left 
        if(key < root.key)
        {
            root.left = insert(root.left, key);
        }
        //if greater than root, place to the right
        if(key > root.key)
        {
            root.right = insert(root.right, key);
        }
        //return point of insertion 
        return root;
    }

    //helper method to find the immed pred
    static int pred(Node root, int pred)
    {
        int closestValue = 0;
        //check through whole tree, start at root
        while(root != null)
        {
            //if key is less than what we need - need to travel right
            if(root.key < pred)
            {
                closestValue = root.key;
                root = root.right; // moving along
            }
            else // go left 
            {
                root = root.left; //too big or equal 
            }
        }
        return closestValue;
    }

    public static int permitCost(int[] heights, int[] requests)
    {
        //set up tree
        Node root = null;
        for(int i = 0; i < heights.length; i++)
        {
            //insert all building heights into tree
            root = insert(root, heights[i]);
        }

        int totalCost = 0;
        //search through find cost via tree for every request
        for(int i = 0; i < requests.length; i++)
        {
            //cost = pred of this 
            totalCost = totalCost + pred(root, requests[i]);
            //reinsert bc need new values to determine future permit costs 
            root = insert(root, requests[i]); 
        }
        //return costs! 
        return totalCost;
    }
}
