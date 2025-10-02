import java.awt.*;

class ModernWeldingRobot implements WeldingMachine {
    @Override
    public void weld(double power) {
        System.out.println("Modern welding with power " + power);
    }
    @Override
    public void start() {
        System.out.println("Modern welding started");
    }
    @Override
    public void stop() {
        System.out.println("Modern welding stopped");

    }
    @Override
    public void operate() {
        weld(1.0);
    }
}