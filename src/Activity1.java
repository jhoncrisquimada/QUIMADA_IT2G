import java.util.Random;
import java.util.Scanner;

public class Activity1 {

    public void userGreeting(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name: ");
        String name = sc.nextLine();
        System.out.println("Enter birth year: ");
        int byear = sc.nextInt();
        System.out.println("---------------------------------");
        System.out.println("Greetings ");
    }

}