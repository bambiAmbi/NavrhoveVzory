import java.util.HashMap;
import java.util.Map;

public final class MobileDeviceRegistry {
    private final Map<String, Prototype<MobileDevice>> prototypes = new HashMap<>();

    public void addPrototype(String key, Prototype<MobileDevice> mobileDevicePrototype) {
        prototypes.put(key, mobileDevicePrototype);
    }

    public MobileDevice getPrototype(String key) {
        Prototype<MobileDevice> prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Unknown mobile device prototype: " + key);
        }
        return prototype.clone();
    }
}