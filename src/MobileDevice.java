public final class MobileDevice implements Prototype<MobileDevice> {
    String ram;
    String storage;
    String brand;
    String batteryCapacity;
    String screenSize;


    MobileDevice (String ram, String storage, String brand, String batteryCapacity, String screenSize) {
        this.ram = ram;
        this.storage = storage;
        this.brand = brand;
        this.batteryCapacity = batteryCapacity;
        this.screenSize = screenSize;
    }

    @Override
    public MobileDevice clone() {
        return new MobileDevice(ram, storage, brand, batteryCapacity, screenSize);
    }

    @Override
    public String toString() {
        return "MobileDevice{" +
                "ram=" + ram +
                ", storage=" + storage +
                ", brand='" + brand + '\'' +
                ", batteryCapacity='" + batteryCapacity + '\'' +
                ", screenSize='" + screenSize + '\'' +
                '}';
    }
}
