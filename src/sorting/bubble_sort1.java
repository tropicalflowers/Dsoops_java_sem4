package sorting;
import java.util.Scanner;


public class bubble_sort1 {
    public static void main(String[] args){
        int lenght;
        Scanner name_of_object=new Scanner(System.in);
        //int[] array;
        System.out.print("enter number of elements in array: ");
        lenght=name_of_object.nextInt();

        int[] array=new int[lenght];
        for (int i=0; i< array.length; i++){
            System.out.print("enter the " + i + "th element: ");
            array[i]=name_of_object.nextInt();
        }
        System.out.println("ARRAY IS: ");
        for (int i=0; i< array.length; i++){
            System.out.print(array[i]+ " ");
        }

        System.out.println("BUBBLE SORT LETS GOOO");
        for(int  i=0; i< array.length-1; i++){
            for (int j=0; j< array.length-i-1; j++){
                if (array[j]>array[j+1]){
                    int temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }


            }
        }

        System.out.println("Sorted array is:");
        for (int i=0; i< array.length; i++){
            System.out.print(array[i]+ " ");
        }

        name_of_object.close();
    }
}
