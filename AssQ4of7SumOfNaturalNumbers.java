import java.util.Scanner;

public class AssQ4of7SumOfNaturalNumbers 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number (n): ");
        int n = input.nextInt();

        int i = 1;   
        int sum = 0;

        while (i <= n)
        {
            sum += i;
            i++;
        }
        System.out.println("Sum of natural numbers from 1 to " + n + " is: " + sum);
    }   
}
