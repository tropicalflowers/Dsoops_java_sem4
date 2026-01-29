package printf;

public class first {
    public static void main(String[] args){
        String name="Spongebob";
        char firstletter='S';
        int age=30;
        double height=60.5;
        boolean isemployed=true;
        //FOR PRINTF STATEMENTS WE HAVE TO USE NEWLINE CHAR AT TEH END TOO
        System.out.printf("Hello %s\n" , name); //%s for string
        System.out.printf("Your name starts with: %c\n", firstletter); //for char we use %c
        System.out.printf("Your age is: %d\n", age );
        System.out.printf("Your height is: %.2f\n", height);
        System.out.printf("Employed: ", isemployed);
        System.out.printf("%s is %d years old\n", name, age);



    }
}
