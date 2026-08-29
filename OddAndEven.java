import java.util.Scanner;

public class OddAndEven
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=".repeat(50));
        System.out.print("Enter any Integer: ");
        float number = scanner.nextFloat();

        while (number != 3.14159f)
        {
            if ((number % 2) == 0 && number <= 10000000)
            {
                System.out.println("This number is EVEN!");
            }

            else if ((number % 2) == 1 && number <= 10000000)
            {
                System.out.println("This number is ODD!");
            }

            else
            {
                System.out.println("INVALID INPUT! PLEASE ENTER A VALID NUMBER!");
            }

            System.out.println("-".repeat(40));
            System.out.print("Enter any Integer: ");
            number = scanner.nextFloat();
        }

        System.out.println("Exiting Number Checker...GOODBYE!");
        System.out.println("=".repeat(50));
        scanner.close();
    }
}