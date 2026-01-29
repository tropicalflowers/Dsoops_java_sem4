package math;
import java.util.Scanner;

public class hypoteneuse_activity {
    public static void main(String[] args){
        Scanner name_of_object=new Scanner(System.in);

        double a;
        double b;
        double c;
        System.out.print("Enter lenght of side A: ");
        a=name_of_object.nextDouble();
        System.out.print("Enter lenght of side B: ");
        b=name_of_object.nextDouble();
        /*System.out.print("Enter length of side C: ");
        c=name_of_object.nextDouble();*/
        c=Math.sqrt(Math.pow(a,2)+Math.pow(b,2));
        System.out.println("the hypotenuese (side c) is: " + c);





        name_of_object.close();


    }
}
