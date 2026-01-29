package enhanced_switches;
import java.util.Scanner;


public class first {
    public static void main(String[] args){
        Scanner name_of_object=new Scanner(System.in);
        String day=name_of_object.nextLine();

        //String day="monday";
        switch(day){
            /*case "monday"-> System.out.println("weeekday");
            case "tuesday"-> System.out.println("weekday");
            case "wednesday"-> System.out.println("weekday");
            case "thursday"-> System.out.println("weekday");
            case "friday"-> System.out.println("weekday");*/
            case "monday", "tuesday", "wednesday", "thursday", "friday" -> System.out.println("weekday");
            case "saturday"-> System.out.println("weekend");
            case "sunday"-> System.out.println("weekend");

            default-> System.out.println("enter a valid day");



        }
        name_of_object.close();


    }
}
