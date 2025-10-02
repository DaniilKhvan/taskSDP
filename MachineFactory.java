class ModernMachineFactory extends MachineFactory {
    @Override
    public ConveyorBelt createConveyorBelt() {
        return new ConveyorBelt();
    }
    @Override
    public WeldingMachine createWeldingMachine() {
        return new ModernWeldingRobot();
    }
    @Override
    public PaintingMachine createPaintingMachine() {
        return new ModernPaintingMachine();
    }
    @Override
    public PackagingMachine createPackagingMachine() {
        return new ModernPackagingUnit();
    }
}