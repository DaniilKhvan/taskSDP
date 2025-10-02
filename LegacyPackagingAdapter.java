class LegacyPackagingAdapter implements PackagingMachine {
    private LegacyPackagingMachine legacy;
    public LegacyPackagingAdapter(LegacyPackagingMachine legacy) {
        this.legacy = legacy;
    }
    @Override
    public void packageProduct(String productType) {
        String mode = productType.equalsIgnoreCasw("normal") ? "careful" : "standart";
        legacy.sealBox(mode);
    }
    @Override
    public void start() {
        System.out.println("Stopping legacy packaging machine");
    }
    @Override
    public void operate() {
        packageProduct("standart");
    }
}