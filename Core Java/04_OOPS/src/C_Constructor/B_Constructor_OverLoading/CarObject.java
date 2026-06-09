package C_Constructor.B_Constructor_OverLoading;


public class CarObject {

    // main method: create several CarClass instances using different overloaded constructors
    static void main() {

        CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);
        Car1.DisplayInfo();


        CarClass Car2 = new CarClass("Mercedes","Red","35 Km/L");
        Car2.DisplayInfo();

        CarClass Car3 = new CarClass("Mercedes","Red");
        Car3.DisplayInfo();

        CarClass Car4 = new CarClass("Mercedes");
        Car4.DisplayInfo();


    }
}
