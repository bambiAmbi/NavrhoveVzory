public final class SmartphoneBuilder implements MobileBuilder{

    String ram = "16 GB";
    String storage = "128 GB";
    String brand = "Samsung";
    String batteryCapacity = "2200 mAh";
    String screenSize = "5.6'";


    @Override
    public SmartphoneBuilder ram(String ram) {
        this.ram = ram;
        return this;
    }

    @Override
    public SmartphoneBuilder storage(String storage) {
        this.storage = storage;
        return this;
    }

    @Override
    public SmartphoneBuilder brand(String brand) {
        this.brand = brand;
        return this;
    }

    @Override
    public SmartphoneBuilder batteryCapacity(String batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
        return this;
    }

    @Override
    public SmartphoneBuilder screenSize(String screenSize) {
        this.screenSize = screenSize;
        return this;
    }

    @Override
    public MobileDevice build() {
        return new MobileDevice(ram, storage, brand, batteryCapacity, screenSize);
    }
}
