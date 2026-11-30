package student;

public class MolecularMass
{ 
    public static void main(String[] args)
    {
        java.util.Scanner kb = new java.util.Scanner(System.in);
        System.out.print("Enter the molecule: ");
        String molString = kb.nextLine();     
        System.out.print("Your Molecular Weight is: " + calculate(molString));
    }

    public static int calculate(String m)
    {
        //creating stack 
        IntStack stack = new IntStack();
        //total to add upp all the individual masses 
        int total = 0;

        //start of all if - all possible inputs 
        for(int i = 0; i < m.length(); i++)
        {
            //breaking input into chars
            char input = m.charAt(i);
            //input is H
            if(input == 'H')
            {
                stack.push(1);
            }
            //input is O
            else if(input == 'O')
            {
                stack.push(16);
            }
            //input is C
            else if(input == 'C')
            {
                stack.push(12);
            }
            //input is right parenthesis 
            else if(input == '(')
            {
                stack.push(-1);
            }
            //input is left parenthesis 
            else if(input == ')')
            {
                int runningSum = 0;
                //pop till see right paren
                while(stack.peek() != -1)
                {
                    runningSum += stack.pop();
                }
                stack.pop();
                stack.push(runningSum);
            }
            //input is an integer between 2 and 9 
            else if(input >= '2' && input <= '9')
            {   
                int mutilplier = input - '0';
                int data = stack.pop();
                stack.push(mutilplier * data);
            }
        }
        //adding all the items on the stack - get end output 
        int data = stack.pop();
            while(data != -1)
            {
                total += data;
                data = stack.pop();
            }
        return total;
    }
}
