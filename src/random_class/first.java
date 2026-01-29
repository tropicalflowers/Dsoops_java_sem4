package random_class;
import java.util.Random;

public class first {
    public static void main(String[] args){
        Random name_of_object=new Random();
        int number;
        number=name_of_object.nextInt();
        System.out.println(number);


        int number2;
        System.out.print("a random number between 1 to 10 is: ");
        number2=name_of_object.nextInt(1,11); //first number is inclusive and the second is exclusive
        System.out.println(number2);

        double number3;
        System.out.print("random double is: ");
        number3=name_of_object.nextDouble(1,5);
        System.out.println(number3);

        boolean heads;
        System.out.println("RANDOM COIN TOSS LETS GOOO");
        heads=name_of_object.nextBoolean();
        if(heads){
            System.out.println("YOU GOT: heads");
        }
        else{
            System.out.println("YOU GOT TAILS");
        }



    }

}
