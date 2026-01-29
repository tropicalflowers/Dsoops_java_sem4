package if_statements;
import java.util.Scanner;
public class isEmpty_in_string {
    public static void main(String[] args){
        Scanner name_of_object=new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name=name_of_object.nextLine();

        if (name.isEmpty()){
            System.out.println("YOU SKIPPED THE PROMPT!");
        }
        else{
            System.out.println("hi "+ name + " !");
        }

    }
}
