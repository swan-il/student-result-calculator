
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name of the student:");
        String name = sc.nextLine();

        System.out.println("Enter the mark for subject 1:");
        int m1 = sc.nextInt();

        System.out.println("Enter the mark for subject 2:");
        int m2 = sc.nextInt();

        System.out.println("Enter the mark for subject 3:");
        int m3 = sc.nextInt();

        double avg = (m1 + m2 + m3) / 3.0;

        System.out.println("Student Name: " + name);
        System.out.println("Average: " + avg);

        if (m1 >= 40 && m2 >= 40 && m3 >= 40) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }

        sc.close();
    }
}
