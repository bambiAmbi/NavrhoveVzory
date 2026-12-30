public final class TabletBuilder extends AbstractMobileBuilder {

    @Override
    protected int defaultRam() {
        return 16;
    }

    @Override
    protected String defaultStorage() {
        return "256 GB";
    }

    @Override
    protected String defaultBrand() {
        return "Apple";
    }

    @Override
    protected String defaultBatteryCapacity() {
        return "3800 mAh";
    }

    @Override
    protected String defaultScreenSize() {
        return "10.1'";
    }
}
