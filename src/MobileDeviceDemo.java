public class MobileDeviceDemo {
    public static void main(String[] args) {

        MobileDeviceRegistry registry = new MobileDeviceRegistry();
        MobileDevice mobilPrototype = new SmartphoneBuilder().build();
        registry.addPrototype("mobil2", mobilPrototype);

        MobileDevice firstDevice = registry.getPrototype("mobil2");
        MobileDevice secondDevice = registry.getPrototype("mobil2");

        System.out.println("Prototype:" + mobilPrototype);
        System.out.println("Clone:" + firstDevice);
        System.out.println(firstDevice.ram);

        MobileDevice mobil1 = new SmartphoneBuilder().build();
        MobileDevice mobil2 = new SmartphoneBuilder().build();
        MobileDevice tablet1 = new TabletBuilder().build();

        MobileGroup mobileGroup = new MobileGroup();
        mobileGroup.add(mobil1);
        mobileGroup.add(mobil2);
        mobileGroup.add(tablet1);
        mobileGroup.add(new InsuranceDecorator(new WarrantyDecorator(mobil2, 2), "poškození a krádež"));

        System.out.println("Počet RAM u prvního mobilu: " + mobil1.getRam() + " GB.");
        System.out.println("Počet RAM ve všech zařízení: " + mobileGroup.getRam() + " GB.");

        System.out.println("Výpiš všech zařízení");
        System.out.println("Krátký popis prvního mobilu: " + mobil1.getDescription(DescriptionFormatter.SHORT));
        System.out.println(mobileGroup.getDescription());

        try {
            new SmartphoneBuilder().ram(0).build();
        } catch (IllegalArgumentException e) {
            System.out.println("Validace zamítla neplatné zařízení: " + e.getMessage());
        }

    }
}
