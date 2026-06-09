package B_ClassAndObject.Way_1;



public class CarObject {

    static void main() {

        // 🚗 Step 1: Create the first Car object and store its reference in Car1.
        CarClass Car1 = new CarClass();

        // 📝 Step 2: Assign values to the properties of Car1.
        Car1.Brand = "BMW";
        Car1.Color = "Blue";
        Car1.Mileage = "45 Km/L";
        Car1.Price = 2500000;

        // 📋 Step 3: Display the details of Car1.
        Car1.DisplayInfo();


        // 🚗 Step 4: Create another Car object to represent a different car.
        CarClass Car2 = new CarClass();

        // 📝 Step 5: Assign values to the properties of Car2.
        Car2.Brand = "Mercedes";
        Car2.Color = "Red";
        Car2.Mileage = "35 Km/L";
        Car2.Price = 3500000;

        // 📋 Step 6: Display the details of Car2.
        Car2.DisplayInfo();
    }
}
