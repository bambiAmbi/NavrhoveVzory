import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class MobileGroup implements MobileComponent, Iterable<MobileComponent> {

    private final List<MobileComponent> devices = new ArrayList<>();

    public void add(MobileComponent device) {
        devices.add(device);
    }

    @Override
    public Iterator<MobileComponent> iterator() {
        return Collections.unmodifiableList(devices).iterator();
    }

    @Override
    public int getRam() {
        int total = 0;

        for (MobileComponent device : this) {
            total += device.getRam();
        }

        return total;
    }

    public String getDescription() {
        String descriptions = "";

        for (MobileComponent device : this) {
            descriptions += device.getDescription() + "\n";
        }

        return descriptions;
    }
}

