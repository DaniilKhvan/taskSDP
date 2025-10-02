public class Main {
    public static void main(String[] args) {
        MachineFactory factory = new ModernMachineFactory();
        ConveyorBelt conveyor = factory.createConveyorBelt();
        WeldingMachine modernWelding = factory.createWeldingMachine();
        PaintingMachine painting = factory.createPaintingMachine();
        PackagingMachine modernPackaging = factory.createPackagingMachine();
        LegacyWeldingMachine legacyWelding = new LegacyWeldingMachine();
        WeldingMachine adaptedWelding = new LegacyWeldingAdapter(legacyWelding);
        LegacyPackagingMachine legacyPackaging = new LegacyPackagingMachine();
        PackagingMachine adaptedPackaging = new LegacyPackagingAdapter(legacyPackaging);
        ProductionLineController controller = new ProductionLineController();
        controller.addMachine(conveyor);
        controller.addMachine(modernWelding);
        controller.addMachine(painting);
        controller.addMachine(modernPackaging);
        controller.addMachine(adaptedWelding);
        controller.addMachine(adaptedPackaging);

        // Run the production cycle
        controller.runProductionCycle();
    }
}