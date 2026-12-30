public final class MobileDevice implements Prototype<MobileDevice>, MobileComponent {
    int ram;
    String storage;
    String brand;
    String batteryCapacity;
    String screenSize;


    MobileDevice (int ram, String storage, String brand, String batteryCapacity, String screenSize) {
        this.ram = ram;
        this.storage = storage;
        this.brand = brand;
        this.batteryCapacity = batteryCapacity;
        this.screenSize = screenSize;
        MobileDeviceValidator.validateAll(this);
    }

    public int getRam() {
        return ram;
    }

    @Override
    public MobileDevice clone() {
        return new MobileDevice(ram, storage, brand, batteryCapacity, screenSize);
    }

    @Override
    public String getDescription() {
        return getDescription(DescriptionFormatter.DETAILED);
    }

    public String getDescription(DescriptionFormatter formatter) {
        return formatter.format(this);
    }
}
