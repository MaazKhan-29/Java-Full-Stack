package E_Encapsulation;

/*
 * Topic: Encapsulation - Usage (Detailed Notes)
 * Explanation and walkthrough:
 * This file demonstrates creating an object of CarClass (which hides its fields with private access),
 * then using public getters to read values and public setters to update them.
 *
 * Key observations:
 * - Direct access to private fields (e.g., Car1.Brand) is not allowed and will cause a compile-time error.
 * - Getters provide read access; setters provide controlled write access where validation can be added.
 *
 * Example steps in this file:
 * 1) Create CarClass object with initial values.
 * 2) Call DisplayInfo() to print the state.
 * 3) Use getters to read individual fields.
 * 4) Use setters to change fields; observe updated state with getters/DisplayInfo.
 *
 * Revision exercises:
 * - Try uncommenting the line that prints Car1.Brand and observe the compiler error about private access.
 * - Add validation to setMileage or setBrand to practice defensive programming.
 */
public class CarObject {

    // main method: demonstrates getters/setters and shows encapsulation in action
    static void main() {

        CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);
        Car1.DisplayInfo();


        System.out.println("\n\nGetter & Setter:\n " +"1) Getter Operation\n"+
                "getBrand: " + Car1.getBrand()+
                "\ngetColor: " + Car1.getColor()+
                "\ngetMileage: "+ Car1.getMileage()+
                "\ngetPrice: "+ Car1.getPrice()
        );

        Car1.setBrand("Mercedes");
        Car1.setColor("Blue");
        Car1.setMileage("40 KM/l");
        Car1.setPrice(35000000);

        System.out.println("2) Values After Setter Operation\n"+
                "getBrand: " + Car1.getBrand()+
                "\ngetColor: " + Car1.getColor()+
                "\ngetMileage: "+ Car1.getMileage()+
                "\ngetPrice: "+ Car1.getPrice()
        );

        // if run below line getting this error "java: Brand has private access in E_Encapsulation.CarClass"
        //System.out.println(Car1.Brand);


    }
}
