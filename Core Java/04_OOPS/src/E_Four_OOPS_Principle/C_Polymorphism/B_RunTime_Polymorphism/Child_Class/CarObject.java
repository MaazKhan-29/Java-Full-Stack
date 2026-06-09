
package E_Four_OOPS_Principle.C_Polymorphism.B_RunTime_Polymorphism.Child_Class;

import E_Four_OOPS_Principle.C_Polymorphism.B_RunTime_Polymorphism.Parent_Class.Vehicle;

public class CarObject {
    static void main() {
        CarClass Car1 = new CarClass("BMW","LightBlue","46 KM/L",3600000,"199 BHP","M4 Pro Sports Edition");
        Car1.DisplayInfo();
        Car1.start();

        Vehicle Car2=new CarClass("ROlls Royals","Phantom Black","50 KM/L",70000000,"300 BHP","Roll Royce Phantom");
        Car2.DisplayInfo();
        Car2.start();

        Vehicle Car3=new CarClass("TOYOTA","Blue","50 KM/L",60000000,"230 BHP","Supra M4");
        Car3.DisplayInfo();
        Car3.start();


    }
}
