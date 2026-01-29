package inputs;

import java.util.Scanner;

public class taking_input1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter you name: ");
        String name = scanner.nextLine();

        System.out.print("enter you name again: ");
        String name2 = scanner.next();

        System.out.print("enter your age: ");
        int age = scanner.nextInt();

        System.out.println("hello " + name);
        System.out.println("your name without spaces is: " + name2);
        System.out.println("your age is: " + age);

        scanner.close();
    }
}