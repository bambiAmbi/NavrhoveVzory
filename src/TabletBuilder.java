public final class TabletBuilder implements MobileBuilder{

    String ram = "16 GB";
    String storage = "256 GB";
    String brand = "Apple";
    String batteryCapacity = "3800 mAh";
    String screenSize = "10.1'";


    @Override
    public MobileBuilder ram(String ram) {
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
    public MobileDevice build() {
        return new MobileDevice(ram, storage, brand, batteryCapacity, screenSize);
    }
}
