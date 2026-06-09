package E_Operators.Code;


public class D_Logical_Operators {

    public static void main(String[] args) {

        boolean isAdult = true;
        boolean hasLicense = true;

        // Logical AND
        boolean andResult = isAdult && hasLicense;
        System.out.println("Logical AND (true && true) = " + andResult);

        // Logical OR
        boolean orResult = isAdult || false;
        System.out.println("Logical OR (true || false) = " + orResult);

        // Logical NOT
        boolean notResult = !isAdult;
        System.out.println("Logical NOT (!true) = " + notResult);

        // Practical Example
        boolean canDrive = isAdult && hasLicense;
        System.out.println("Can Drive = " + canDrive);
    }
}