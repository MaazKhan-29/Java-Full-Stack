package D_Methods.Code;


public class C_Parameters_Arguments_And_Return_Type {

    public static void main(String[] args) {


        addNumbers(10, 20);


        int result = calculateSum(50, 25);

        System.out.println("Returned Result = " + result);


        String message = getCourseName();

        System.out.println(message);
    }


    public static void addNumbers(int a, int b) {

        System.out.println("Addition = " + (a + b));
    }


    public static int calculateSum(int a, int b) {

        return a + b;
    }


    public static String getCourseName() {

        return "Java Programming";
    }
}