import java.util.Scanner;

public class SafeInput
{
    public static int getRangedInt(Scanner in, String prompt, int low, int high)
    {
        int input;

        do
        {
            System.out.print(prompt + ": ");

            while (!in.hasNextInt())
            {
                System.out.print("Invalid input. " + prompt + ": ");
                in.next();
            }

            input = in.nextInt();
        }
        while (input < low || input > high);

        return input;
    }
}
