package C_Constructor.A_Basic_Constructor;





public class CarObject {

    // main method: instantiate CarClass objects and call DisplayInfo to show their state
    static void main() {

        CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);

        Car1.DisplayInfo();



        CarClass Car2 = new CarClass("Mercedes","Red","35 Km/L",3400000);

        Car2.DisplayInfo();
    }
}
