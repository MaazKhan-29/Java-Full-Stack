package E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamA;

import E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamB.CarControl;

public class SportsCar implements CarControl {

    @Override
    public void turnRight(){
        System.out.println("Sports Turning Right");
    }

    @Override
    public void turnLeft(){
        System.out.println("Sports Turning Left");
    }

    @Override
    public void applyBrakes(){
        System.out.println("Sports Applying Brake");
    }

}
