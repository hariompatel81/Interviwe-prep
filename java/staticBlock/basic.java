public class basic {
    final static int x;
    void meth1(){
        System.out.println("meth1() called");
        //x=10; // final variable cannot be reassigned
    }

    static void meth2(){
        System.out.println("meth2() called");
        //x=20; // final variable can be assigned only once
    }

    static {
        x = 50; // final variable assigned in static block
        System.out.println("First static block called, x = "+ x );
    }

    public static void main(String[] args) {
        System.out.println("main() called");
    }

    static {
        //x = 100; // final variable cannot be reassigned
        System.out.println("Second static block called");
    }
}