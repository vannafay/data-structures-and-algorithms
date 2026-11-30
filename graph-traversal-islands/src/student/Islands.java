package student;

import java.util.Scanner;

/**
 * GAME PLAN:
 *  A depth first search 
 */
public class Islands
{
    public static int countIslands(String filename)
    {
        Scanner scan;
        try {
            scan = new Scanner(new java.io.File(filename));
        } catch (java.io.IOException e) {
            return -1;
        }

        //reading the size of the grid - need this to make visited array for dfs
        int n = scan.nextInt();
        //moving along 
        scan.nextLine();
        //create map with known size 
        char[][] map = new char[n][n];

        //go through map and populate eith file data
        for(int i = 0; i < n; i++)
        {
            //read a row
            String row = scan.nextLine();
            //go through characters, put in boxes
            for(int j = 0; j < n; j++)
            {
                //storing . or *
                map[i][j] = row.charAt(j);
            }
        }

        //create visitied array for dfs
        boolean[][] visited = new boolean[n][n];

        //loop through and look for islands!
        int islandCount = 0;
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                //this means new island! 
                if(map[i][j] == '*' && visited[i][j] == false)
                {
                    dfs(map, visited, i, j, n);
                    islandCount++;
                }
            }
        }
        //return num of island!
        return islandCount;
    }

    //private helper method! performs dfs
    private static void dfs(char[][] map, boolean[][] visited, int i, int j, int n)
    {
        //check the edges, don't go off map
        if(i < 0 || j < 0 || i >= n || j >= n)
        {
            return; //invalid!
        }

        //check base case - not an island or already seen
        if(map[i][j] == '.' || visited[i][j] == true)
        {
            return; 
        }

        //mark as seen if made it this far
        visited[i][j] = true;
        //recursive calls!!
        //must check every single direction an island could be connected 
        /**
         * (i-1, j-1)  (i-1, j)  (i-1, j+1)
         * (i, j-1)      ME      (i, j+1)
         * (i+1, j-1)  (i+1, j)  (i+1, j+1)
         */
        dfs(map, visited, i-1, j-1, n); //top left
        dfs(map, visited, i-1, j, n); //top 
        dfs(map, visited, i-1, j+1, n); //top right
        dfs(map, visited, i, j-1, n); //left 
        dfs(map, visited, i, j+1, n); //right
        dfs(map, visited, i+1, j-1, n); //bottome left
        dfs(map, visited, i+1, j, n); //bottom
        dfs(map, visited, i+1, j+1, n); //bottom right

    }   

}