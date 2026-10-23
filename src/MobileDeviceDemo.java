public class MobileDeviceDemo {
    public static void main(String[] args) {

        MobileDeviceRegistry registry = new MobileDeviceRegistry();
        MobileDevice mobilPrototype = new SmartphoneBuilder().build();
        registry.addPrototype("mobil2", mobilPrototype);

        MobileDevice firstDevice = registry.getPrototype("mobil2");
        MobileDevice secondDevice = registry.getPrototype("mobil2");

        System.out.println("Prototype:" + mobilPrototype);
        System.out.println("Clone:" + firstDevice);
        System.out.println("");
    }
}
