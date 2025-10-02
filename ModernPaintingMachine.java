class ModernPaintingMachine implements PaintingMachine {
    @Override
    public void paint(String color) {
        System.out.println("Modern painting with color " + color);
    }
    @Override
    public void start() {
        System.out.println("Modern painting started");
    }
    @Override
    public void stop() {
        System.out.println("Modern painting stopped");
    }
    @Override
    public void operate() {
        paint("seroburomalinovyi");
    }
}