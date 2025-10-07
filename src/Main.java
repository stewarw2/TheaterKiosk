import java.util.Scanner;
public class Main {
    static void main() {
        Scanner in = new Scanner(System.in);
        int age = 0;
        int ENTRY_AGE = 21;

        System.out.println("Please enter your age:");
        age = in.nextInt();

        if (age >= ENTRY_AGE)
        {
            System.out.println("You may drink responsibly! Please take the wrist band from the dispenser.");
        }
        else
        {
            return;
        }
    }
}
