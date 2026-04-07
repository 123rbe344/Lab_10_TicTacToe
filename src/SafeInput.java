import java.util.Scanner;
public class SafeInput
{
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" +prompt + " ");
            retString = pipe.nextLine();
        }while(retString.length() == 0);
        return retString;
    }
    public static int getInt(Scanner pipe, String prompt)
    {
        int retVal = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + " ");
            if(pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("You put " + pipe.nextLine());
                System.out.println("not a valid integer.");
            }
        }
        while(!done);
        return retVal;
    }
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + " ");
            if(pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("You put" + pipe.nextLine());
                System.out.println("not a valid double.");
            }
        }
        while(!done);
        return retVal;
    }
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + "  " + high + "] ");
            if(pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine();
                if(retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("must be between " + low + " and " + high);
                }
            }
            else
            {
                System.out.println("You put" + pipe.nextLine());
                System.out.println("not a valid integer.");
            }
        }
        while(!done);
        return retVal;
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        boolean done = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]");
            if(pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();
                if(retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("must be between " + low + " and " + high);
                }
            }
            else
            {
                System.out.println("You put" + pipe.nextLine());
                System.out.println("not a valid double.");
            }
        }
        while(!done);
        return retVal;
    }
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;
        do
        {
            System.out.print("\n" + prompt + "Y or N");
            response = pipe.nextLine();
            if(response.equalsIgnoreCase("Y"))
            {
                return true;
            }
            else if(response.equalsIgnoreCase("N"))
            {
                return false;
            }
            else
            {
                System.out.println("Y or N.");
            }
        }
        while(true);
    }
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response;
        do
        {
            System.out.print("\n" + prompt);
            response = pipe.nextLine();
            if(response.matches(regEx))
            {
                return response;
            }
            else
            {
                System.out.println("does not match format");
            }
        }
        while(true);
    }

    public static void prettyHeader(String msg)
    {
        final int TOTAL_WIDTH = 60;
        final int INNER_WIDTH = TOTAL_WIDTH - 6;
        for(int i = 0; i < TOTAL_WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();
        int leftSpaces = (INNER_WIDTH - msg.length()) / 2;
        int rightSpaces = INNER_WIDTH - msg.length() - leftSpaces;
        System.out.print("***");
        for(int i = 0; i < leftSpaces; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for(int i = 0; i < rightSpaces; i++)
        {
            System.out.print(" ");
        }
        System.out.println("***");
        for(int i = 0; i < TOTAL_WIDTH; i++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}
