package for_loops;

import java.util.Scanner;

public class square_pattern {
    public static void main(String Args[]){
        Scanner name_of_obejct=new Scanner(System.in);
        int rows;
        int columns;
        char symbol;
        System.out.print("enter number of rows: ");
        rows=name_of_obejct.nextInt();
        System.out.print("enter number of columns:");
        columns=name_of_obejct.nextInt();
        System.out.print("enter the symbol to use: ");
        symbol=name_of_obejct.next().charAt(0);

        for (int i=0; i<columns; i++){
            for (int j=0; j<rows; j++){
                System.out.print(symbol);
            }
            System.out.println();
        }



    }
}
