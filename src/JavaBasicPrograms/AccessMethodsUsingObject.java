package JavaBasicPrograms;

public class AccessMethodsUsingObject {

    void m2(int a, String b){
        System.out.println("inside method m2() with 2 parameter");
        System.out.println("parameter 1 is "+a);
        System.out.println("parameter 2 is "+b);
    }

    void m1(){
        AccessMethodsUsingObject object = new AccessMethodsUsingObject();
        object.m2(1000, "Test");
        System.out.println("inside method m1() , no parameter");
    }

    public static void main(String[] args) {
        AccessMethodsUsingObject object = new AccessMethodsUsingObject();
        //syntax for calling methods

        //objName.methodName(parameters);
        object.m2(10000, "Java");

        //objName.methodName();
       // object.m1();

        object.m3(true, "Java Program", 123123, 'a' );

    }

    void m3(boolean aa, String nn, int age, char c){
        System.out.println("void method m3() with 4 parameter");
        System.out.println("parameter 1 is "+aa);
        System.out.println("parameter 2 is "+nn);
        System.out.println("parameter 3 is "+age);
        System.out.println("parameter 4 is "+c);
    }
}
