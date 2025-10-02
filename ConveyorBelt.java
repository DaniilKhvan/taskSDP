class ConveyorBelt implements Machine {
    @Override
    public void start() {
        System.out.println("ConveyorBelt started");
    }
    @Override
    public void stop() {
        System.out.println("ConveyorBelt stopped");
    }
    public void operate() {
        System.out.println("Conveying items.");
    }
}