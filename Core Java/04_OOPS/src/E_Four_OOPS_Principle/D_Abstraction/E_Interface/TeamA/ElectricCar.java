package E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamA;

import E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamB.CarControl;

public class ElectricCar implements CarControl {

    @Override
    public void turnRight(){
        System.out.println("Electric Turning Right");
    }

    @Override
    public void turnLeft(){
        System.out.println("Electric Turning Left");
    }

    @Override
    public void applyBrakes(){
        System.out.println("Electric Applying Brake");
    }


}
