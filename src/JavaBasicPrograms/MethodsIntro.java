package JavaBasicPrograms;

public class MethodsIntro {

    //void ==> returns nothing

    int a1 = 100;
    byte bb = -12;


    //syntax
    //Case1
    //(void as we don't want to return anything from this method)
    //return_type  methodName(){
    //}

    void method1(){
        System.out.println("this my first method ");
    }

    void method2(){
    }

    //Case2
    //return_type  methodName(parameters){
    //  we can write down our logic
    //}

    void m1(int a, boolean b, char c){
    }

    void m2(String s){

    }

    void m3(double d, boolean b){

    }

    void addition(int a, int b){
        int result = a + b;
        System.out.println("add of 2 number is "+result);
    }
}
