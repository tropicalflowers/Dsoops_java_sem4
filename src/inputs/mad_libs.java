package inputs;
import java.util.Scanner;

public class mad_libs {
    public static void main(String[] args){
        Scanner name_of_object=new Scanner(System.in);
        String adjectives1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;

        System.out.print("Enter an adjective(descriptive): ");
        adjectives1=name_of_object.nextLine();
        System.out.print("enter a noun(animal or person): ");
        noun1=name_of_object.nextLine();
        System.out.print("enter an adjective(descriptive): ");
        adjective2=name_of_object.nextLine();
        System.out.print("enter a verb ending with i+-ing(i.e.; in present tense): ");
        verb1=name_of_object.nextLine();
        System.out.print("enter an adjective(descriptive): ");
        adjective3=name_of_object.nextLine();


        System.out.println("Today I went to a " + adjectives1 + " zoo");
        System.out.println("In an exibit, I saw a " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 +" and " + verb1 + " !");
        System.out.println("I was "+ adjective3+ " !");
        name_of_object.close();

    }
}
