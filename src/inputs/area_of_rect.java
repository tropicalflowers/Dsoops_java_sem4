package inputs;
import java.util.Scanner;
public class area_of_rect {
    public static void main(String[] args){
        double width=0;
        double height=0;
        double area=0;

        Scanner name_pf_object= new Scanner(System.in);
        System.out.print("enter width: ");
        width=name_pf_object.nextDouble();

        System.out.print("enter height: ");
        height=name_pf_object.nextDouble();

        area=width*height;
        System.out.println("the area of the given rect is: "+ area);

        name_pf_object.close();

    }
}
