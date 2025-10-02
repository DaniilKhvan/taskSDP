class LegacyWeldingAdapter implements WeldingMachine {
    private LegacyWeldingMachine legacy;
    public LegacyWeldingAdapter(LegacyWeldingMachine legacy) {
        this.legacy = legacy;
    }
    @Override
    public void weld(double power) {
        legacy.startWeld((int)power*10);
    }
    @Override
    public void start() {
        System.out.println("Starting legacy weld adapted");
    }
    @Override
    public void stop() {
        System.out.println("Stopping legacy weld adapted");
    }
    @Override
    public void operate() {
        weld(5.0);
    }
}