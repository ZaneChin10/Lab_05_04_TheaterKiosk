import java.util.Scanner;

public class Main
{
    public static void main()
    {
        int age;
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your age in years:");
        age = in.nextInt();

        if( age >= 21)
        {
            System.out.println("You get a wristband!");
        }
    }
}
