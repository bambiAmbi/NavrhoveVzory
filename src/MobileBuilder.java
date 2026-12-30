public interface MobileBuilder {

    MobileBuilder ram(int ram);

    MobileBuilder storage(String storage);

    MobileBuilder brand(String brand);

    MobileBuilder batteryCapacity(String batteryCapacity);

    MobileBuilder screenSize(String screenSize);

    MobileDevice build();

}
