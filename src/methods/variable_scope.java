package methods;

public class variable_scope {
    public static void main(String[] args){
        int x=1; //local scope
        System.out.println(x);

        changevalue();

    }
    static void changevalue(){
        int x=2;
        System.out.println(x);

    }
}
