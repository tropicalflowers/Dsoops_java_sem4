package inputs;

import java.util.Scanner;
public class double_input_and_bool {
    public static void main(String[] args){
        Scanner name_of_object=new Scanner(System.in);
        System.out.print("enter a decimal value: ");
        double value=name_of_object.nextDouble();
        System.out.println("the double you entered is: " + value);
        System.out.print("enter true or false: ");
        boolean boolthing=name_of_object.nextBoolean();
        System.out.print("out of true or false you wrote: "+ boolthing);

        name_of_object.close();
    }
}
