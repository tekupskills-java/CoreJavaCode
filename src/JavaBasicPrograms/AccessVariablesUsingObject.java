package JavaBasicPrograms;

public class AccessVariablesUsingObject {

    int age = 25;
    String  name = "Java Program";

    public static void main(String[] args) {
        AccessVariablesUsingObject obj = new AccessVariablesUsingObject();

        //syntax for accessing variables
        //objectName.variableName;

        System.out.println("Access age variable using object "+obj.age);
        System.out.println("Access name variable using object "+obj.name);



    }
}
