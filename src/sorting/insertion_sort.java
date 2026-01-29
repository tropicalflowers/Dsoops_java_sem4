package sorting;

import java.util.Scanner;

public class insertion_sort {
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

        System.out.println("INSERTION SORT LETS GOOO");
        for (int i=0; i<array.length; i++){
            int key=array[i];
            int j=i-1;
            while(j>0 && array[j]>key){
                array[j+1]=array[j];
                j--;
            }
            array[j+1]=key;
        }
    }
}
