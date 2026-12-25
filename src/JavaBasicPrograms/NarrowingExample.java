package JavaBasicPrograms;

public class NarrowingExample {

    public static void main(String[] args) {
        //int  double
        //byte  int
        int large = 129;
        byte smaller = (byte) large;
        System.out.println("value of variable byte "+smaller);  //
        short shortt = (short) large;
        System.out.println("value of variable short "+shortt);  //

    }

}
