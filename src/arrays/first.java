package arrays;
import java.util.Arrays;


public class first {
    public static void main(String[] args){
        String[] fruits={"apple","potato", "banana", "cherry"};
        System.out.println(fruits[0]);
        for(int i=0; i< fruits.length; i++){
            System.out.print(fruits[i]+ " ");
        }
        int numoffruits=fruits.length;

        System.out.printf("elements: %d", numoffruits);
        Arrays.sort(fruits);
        for(String fruit : fruits){
            System.out.println(fruit);
        }
        Arrays.fill(fruits, "pineapple");
        for(String fruits2:fruits){
            System.out.println(fruits2);

        }





    }
}
