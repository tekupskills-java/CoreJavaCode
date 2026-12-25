package Operators;

public class UnaryOperatorsIncrement {

    public static void main(String[] args) {

        //pre increment
        int a = 100;
        System.out.println("pre increment operator "+(++a));  //101
        System.out.println("value of a after pre increment "+(a)); //101
      //  ++a;

       /* Pre-Increment (++i)
       Increments the variable first, then uses the new value.	*/

        /* Post-Increment (i++)
       Uses the current value first, then increments the variable.*/

        //post increment
        int b = 200;
        System.out.println("post increment operator "+(b++));   //200
        System.out.println("value of b after post increment "+(b));  //201
      //  b++;
       /* Post-Increment (i++)
       Uses the current value first, then increments the variable.*/

    }
}
