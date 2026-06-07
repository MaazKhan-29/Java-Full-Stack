package C_Constructor.C_GetterAndSetter;


/*
 * Topic: Getters and Setters - Usage (Detailed Notes and Example)
 * Explanation and step-by-step:
 * 1) Create object with initial values:
 *    CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);
 * 2) Use getters to read values in a controlled manner (e.g., Car1.getPrice()).
 * 3) Use setters to change values (e.g., Car1.setPrice(35000000)); setters are the place
 *    to add validation or side-effects (logging, events) in production code.
 *
 * Example learning tasks:
 * - After calling getters, compare output to DisplayInfo to understand object state.
 * - Add simple validation in a setter (e.g., prevent negative price) to practice defensive coding.
 */
public class CarObject {

    // main method: demonstrate getter and setter usage on CarClass object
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



    }
}
