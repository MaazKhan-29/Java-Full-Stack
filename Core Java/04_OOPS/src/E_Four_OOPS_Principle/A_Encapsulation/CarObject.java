package E_Four_OOPS_Principle.A_Encapsulation;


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

        // if run below line getting this error "java: Brand has private access in E_Four_OOPS_Principle.E_Encapsulation.CarClass"
        //System.out.println(Car1.Brand);


    }
}
