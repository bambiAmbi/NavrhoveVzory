public final class SmartphoneBuilder extends AbstractMobileBuilder {

    @Override
    protected int defaultRam() {
        return 16;
    }

    @Override
    protected String defaultStorage() {
        return "128 GB";
    }

    @Override
    protected String defaultBrand() {
        return "Samsung";
    }

    @Override
    protected String defaultBatteryCapacity() {
        return "2200 mAh";
    }

    @Override
    protected String defaultScreenSize() {
        return "5.6'";
    }
}
