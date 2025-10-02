class ModernPackagingUnit implements PackagingMachine {
    @Override
    public void packageProduct (String productType) {
        System.out.println("Modern packaging " + productType);
    }
    @Override
    public void start () {
        System.out.println("Starting Modern packaging unit");
    }
    @Override
    public void stop () {
        System.out.println("Stopping Modern packaging unit");
    }
    @Override
    public void operate () {
        packageProduct("normal");
    }
}