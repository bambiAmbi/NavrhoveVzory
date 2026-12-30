public interface DescriptionFormatter {

    String format(MobileDevice device);

    DescriptionFormatter DETAILED = device -> "MobileDevice{" +
            "ram=" + device.ram + " GB" +
            ", storage=" + device.storage +
            ", brand='" + device.brand + '\'' +
            ", batteryCapacity='" + device.batteryCapacity + '\'' +
            ", screenSize='" + device.screenSize + '\'' +
            '}';

    DescriptionFormatter SHORT = device -> device.brand + " " + device.ram + " GB / " + device.storage;
}
