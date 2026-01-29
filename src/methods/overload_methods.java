package methods;

public class overload_methods {
    public static void main(String[] args){

        //overloaded methods are when they have the same name but diff argument name
        double a=9;
        double b=8;
        double c=4;
        add(a,b);
        System.out.println(add(a, b));     // calls add(double, double)
        System.out.println(add(a, b, c));  // calls add(double, double, double)




    }
    static double add(double a, double b){
        return a+b;

    }
    static double add(double a, double b, double c){
        return a+b+c;
    }
}
