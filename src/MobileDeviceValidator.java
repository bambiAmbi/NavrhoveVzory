abstract class MobileDeviceValidator {

    private static final MobileDeviceValidator DEFAULT_CHAIN = createDefaultChain();

    private MobileDeviceValidator next;

    static void validateAll(MobileDevice device) {
        DEFAULT_CHAIN.validate(device);
    }

    MobileDeviceValidator setNext(MobileDeviceValidator next) {
        this.next = next;
        return next;
    }

    void validate(MobileDevice device) {
        check(device);
        if (next != null) {
            next.validate(device);
        }
    }

    protected abstract void check(MobileDevice device);

    private static MobileDeviceValidator createDefaultChain() {
        MobileDeviceValidator head = new RamValidator();
        head.setNext(new StorageValidator()).setNext(new BrandValidator());
        return head;
    }

    static final class RamValidator extends MobileDeviceValidator {
        @Override
        protected void check(MobileDevice device) {
            if (device.ram <= 0) {
                throw new IllegalArgumentException("RAM musí být kladná, je: " + device.ram);
            }
        }
    }

    static final class StorageValidator extends MobileDeviceValidator {
        @Override
        protected void check(MobileDevice device) {
            if (device.storage == null || device.storage.isBlank()) {
                throw new IllegalArgumentException("Úložiště nesmí být prázdné");
            }
        }
    }

    static final class BrandValidator extends MobileDeviceValidator {
        @Override
        protected void check(MobileDevice device) {
            if (device.brand == null || device.brand.isBlank()) {
                throw new IllegalArgumentException("Značka nesmí být prázdná");
            }
        }
    }
}
