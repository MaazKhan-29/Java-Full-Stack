package E_Four_OOPS_Principle.D_Abstraction.E_Interface;

import E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamA.ElectricCar;
import E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamA.SportsCar;
import E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamB.CarControl;

public class InterfaceDemo {
    static void main() {

        // Creating ElectricCar Object
        ElectricCar e1=new ElectricCar();

        // Calling methods implemented from CarControls Interface
        e1.turnRight();
        e1.applyBrakes();
        e1.turnLeft();

        // Not Allowed:
        // Cannot create object of an Interface because
        // Interfaces only define a contract and do not
        // provide complete implementation.
        //
        // CarControls myCar = new CarControls() {};

        /**
         * Interface Reference = Child Object
         *
         * CarControls is an Interface.
         * ElectricCar implements CarControls.
         *
         * This is Runtime Polymorphism.
         *
         * Only methods declared inside the Interface
         * can be accessed through the Interface reference.
         */

        CarControl e2=new ElectricCar();

        e2.turnRight();


        // Creating SportsCar Object
        SportsCar s1=new SportsCar();

        // Calling implemented method directly
        s1.turnLeft();
        s1.applyBrakes();
        s1.turnRight();


        /**
         * Interface Reference = Child Object
         *
         * SportsCar implements CarControls.
         *
         * Java allows storing the object of an implementing
         * class inside an Interface reference.
         */
        CarControl s2=new SportsCar();

        s2.turnLeft();

        /**
         * Interface Polymorphism:
         *
         * CarControls
         *      ↑
         *      |
         * -----------------
         * |               |
         * ElectricCar   SportsCar
         *
         * One Interface Reference can refer to
         * multiple implementing classes.
         */

    }
}
