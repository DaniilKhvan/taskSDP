import java.util.ArrayList;
import java.util.List;
class ProductionLineController {
    private List<Machine> machines = new ArrayList<>();
    public void addMachine(Machine machine) {
        machines.add(machine);
    }
    public void runProductionCycle() {
        System.out.println("Starting production cycle...");
        for (Machine machine : machines) {
            machine.start();
        }
        for (Machine machine : machines) {
            machine.operate();
        }
        for (Machine machine : machines) {
            machine.stop();
        }
        System.out.println("Production cycle complete.");
    }
}