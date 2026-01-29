package string_methods;

public class first {
    public static void main(String[] args){
        String name="tanseem";
        int lenght=name.length();
        char letter=name.charAt(0); //index
        int index = name.indexOf("e"); //here write the char for which you need to find the index of
        name=name.toUpperCase();
        System.out.println(name);
        String name2="tanseem kashyap     ";
        name2=name2.trim(); //removes random whitespace char
        System.out.println(name2);

        String name3="tanseem m";
        name3=name3.replace("m", "k");
        System.out.println(name3);
        System.out.println(name.isEmpty());
        System.out.println("the lenght is: "+ lenght);
        System.out.println("char at 0 is: "+ letter);
        System.out.println("the index of char 'e' is: "+ index);

        boolean letsee=name.contains(" ");
        System.out.println(letsee);




    }
}
