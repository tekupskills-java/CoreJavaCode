package JavaBasicPrograms;

public class MoreMethodSyntax {

    //case3
    //when return type is other than void, then we must add return statement inside method
    //return_type methodName(){
        //your code goes here
        //return somevalue;
    //}

    int addition(){
        int result =  1000;
        return result;
    }

    boolean isItGoingToRainToday(){
        return true;
    }


    //case4
    //when return type is other than void, then we must add return statement inside method
    //return_type methodName(parameters){
    //your code goes here
    //return somevalue;
    //}

    int add1(int a,int b, int c){
        int res = a + b + c;
        return res;
    }

    int add11(int m,int n, int c){
        return 100;
    }

    double multiply(double d, long l){
        return 98798798;
    }

}
