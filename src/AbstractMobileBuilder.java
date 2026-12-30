public abstract class AbstractMobileBuilder implements MobileBuilder {

    private Integer ram;
    private String storage;
    private String brand;
    private String batteryCapacity;
    private String screenSize;

    protected abstract int defaultRam();

    protected abstract String defaultStorage();

    protected abstract String defaultBrand();

    protected abstract String defaultBatteryCapacity();

    protected abstract String defaultScreenSize();

    @Override
    public MobileBuilder ram(int ram) {
        this.ram = ram;
        return this;
    }

    @Override
    public MobileBuilder storage(String storage) {
        this.storage = storage;
        return this;
    }

    @Override
    public MobileBuilder brand(String brand) {
        this.brand = brand;
        return this;
    }

    @Override
    public MobileBuilder batteryCapacity(String batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
        return this;
    }

    @Override
    public MobileBuilder screenSize(String screenSize) {
        this.screenSize = screenSize;
        return this;
    }

    @Override
    public final MobileDevice build() {
        return new MobileDevice(
                ram != null ? ram : defaultRam(),
                storage != null ? storage : defaultStorage(),
                brand != null ? brand : defaultBrand(),
                batteryCapacity != null ? batteryCapacity : defaultBatteryCapacity(),
                screenSize != null ? screenSize : defaultScreenSize());
    }
}
