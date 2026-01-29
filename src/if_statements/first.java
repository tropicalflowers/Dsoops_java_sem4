package if_statements;
import java.util.Scanner;
public class first {
    public static void main (String[] args){
        Scanner name_of_object=new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age=name_of_object.nextInt();
        if (age>=65){
            System.out.println("You are a senior!");
        }
        else if(age>=18){
            System.out.println("You are an adult!");
        }
        else if(age<0){
            System.out.println("Ohh yiu haven't been born yet!");
        }
        else if(age==0){
            System.out.println("you're a baby!");
        }
        else{
            System.out.println("Enter a valid thing!!");
        }





    }
}
