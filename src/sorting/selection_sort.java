package sorting;

import java.util.Scanner;

public class selection_sort {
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

        System.out.println("SELECTION SORT LETS GOOO");
        for (int i=0; i<array.length-1; i++){
            int min=i;
            for (int j=1+i; j<array.length; j++){
                if (array[min]>array[j]){
                    min=j;
                }

            }
            int temp=array[i];
            array[i]=array[min];
            array[min]=temp;
        }


        System.out.println("SORTED ARRAY IS: ");
        for (int i=0; i< array.length; i++){
            System.out.print(array[i]+ " ");
        }


    }
}
