package math;
import java.util.Scanner;

public class area_circ_volume {
    public static void main(String[] args){
        Scanner name_of_object=new Scanner(System.in);
        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the radius: ");
        radius=name_of_object.nextDouble();

        circumference=2* Math.PI*radius;
        area= Math.PI*Math.pow(radius,2);
        volume= (4/3.0)*area*radius;

        System.out.println("the circumference is: "+circumference);
        System.out.println("the area is: "+ area);
        System.out.println("the volume is: "+ volume);
        name_of_object.close();
    }
}
