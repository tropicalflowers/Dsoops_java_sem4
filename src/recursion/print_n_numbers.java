package recursion;

import java.util.Scanner;

public class print_n_numbers {

    public static void recursiveCall(int n) {
        if (n == 0) {
            return;
        }

        //recursiveCall(n - 1);
        System.out.print(n+ " ");
        recursiveCall(n-1);
    }

    public static void main(String[] args) {
        System.out.print("Enter a number:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
/*
        recursiveCall(a);
        System.out.println();
        System.out.println("factorial");
        System.out.println(factorial(a));
        System.out.println("Enter two integers: ");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        System.out.println(power(num1, num2));

*/
        System.out.println("fibbonacci");
        System.out.println(fibb(a));




    }

    public static int factorial(int n){
        if(n==0)return 1;
        if(n==1)return 1;
        else
            return n*factorial((n-1));

    }

    public static int power(int n, int power){
        if(power==0)return 1;
        if(power ==1)return n;
        else{
            return n*power(n,power-1);
        }
    }

    public static int fibb(int n){
        if(n==1)return 1;
        if(n==0)return 0;
        else
            return fibb(n-1)+fibb(n-2);
    }
}
