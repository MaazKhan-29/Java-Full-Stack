package E_Four_OOPS_Principle.C_Polymorphism.C_CompileTime_Polymorphism;

public class BoatObject {

    static void main() {
        BoatClass Boat1 = new BoatClass("Lamborgini","Black and white",7);
        Boat1.start();
        Boat1.drive();
        Boat1.stop();

        Boat1.Displayinfo();

        BoatClass Boat2 = new BoatClass("Lamborgini","Black and white");
        Boat2.start();
        Boat2.drive();
        Boat2.stop();

        Boat2.Displayinfo();





    }

}
