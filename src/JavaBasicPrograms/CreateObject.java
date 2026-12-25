package JavaBasicPrograms;

public class CreateObject {

    String name;
    int age;
    long aadharCard;
    String panCard;

    //action perform
    void eat(){
        System.out.println("Indians use hand to to eat something ");
    }

    public static void main(String[] args) {
        //syntax for creating an Object

        //we use new keyword in Java to create an Object
        //ClassName objectName = new ClassName();
        CreateObject obj = new CreateObject();

        CreateObject obj2= new CreateObject();
    }
}
