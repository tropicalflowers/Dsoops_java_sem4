package inputs;

import java.util.Scanner;
public class string_input {
    public static void main(String[] args){
        Scanner name_of_obejct=new Scanner(System.in);
        System.out.print("enter a colour: ");
        String colour=name_of_obejct.nextLine();
        //name_of_obejct.nextLine();
        //we do this if there is an input buffer and it returns an enter instead of the value it was given but since that is not the case here we do not need it
        System.out.println("the colour you entered is: "+ colour);
        name_of_obejct.close();


    }
}
