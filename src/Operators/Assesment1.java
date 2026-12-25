package Operators;

public class Assesment1 {
    public static void main(String[] args) {
      /*  int a = 1, b = 2, c = 3;
        boolean res = (++a == 2) && (++b == 2) || (++c == 4) && (++a == 3); //true && false || true && true
        System.out.println(res + " | a=" + a + ", b=" + b + ", c=" + c); //true a=3 b=3 c=4*/

        int aa = 0;
        // '&' has higher precedence than '&&' and '||'
        boolean res1 = (aa++ == 1) && ((aa++ == 1) & (aa++ == 2)) || (aa++ == 1);
        System.out.println(res1 + " | aa=" + aa);   //true  aa=2
    }
}
