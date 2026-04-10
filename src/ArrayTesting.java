import java.util.Random;
import java.util.Scanner;


{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        int[] dataPoints = new int[30];

        // b. Fill with random values (1–50)
        for (int i = 0; i < dataPoints.length; i = i + 1)
        {
            dataPoints[i] = rnd.nextInt(50) + 1;
        }

        // c. Display with " | "
        for (int i = 0; i < dataPoints.length; i = i + 1)
        {
            if (i > 0)
            {
                System.out.print(" | ");
            }
            System.out.print(dataPoints[i]);
        }
        System.out.println();

        // d. Sum and average
        int sum = 0;
        double average = 0;

        for (int value : dataPoints)
        {
            sum = sum + value;
        }

        if (dataPoints.length > 0)
        {
            average = (double) sum / dataPoints.length;
        }

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);



        int userValue = SafeInput.getRangedInt(in, "Enter an integer value between 1 and 50", 1, 50);

        int count = 0;

        for (int i = 0; i < dataPoints.length; i = i + 1)
        {
            if (dataPoints[i] == userValue)
            {
                count = count + 1;
            }
        }

        System.out.println("The value " + userValue + " was found " + count + " time(s) in the array.");

        int searchValue = SafeInput.getRangedInt(in, "Enter an integer value between 1 and 20", 1, 20);

        boolean found = false;
        int position = -1;

        for (int i = 0; i < dataPoints.length; i = i + 1)
        {
            if (dataPoints[i] == searchValue)
            {
                found = true;
                position = i;
                break;
            }
        }

        if (found)
        {
            System.out.println("The value " + searchValue + " was found at array index " + position + ".");
        }
        else
        {
            System.out.println("The value " + searchValue + " was not found in the array.");
        }
    }
}