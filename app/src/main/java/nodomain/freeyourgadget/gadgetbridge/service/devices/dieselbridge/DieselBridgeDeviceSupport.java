package nodomain.freeyourgadget.gadgetbridge.service.devices.dieselbridge;

import nodomain.freeyourgadget.gadgetbridge.devices.banglejs.BangleJSSampleProvider;
import nodomain.freeyourgadget.gadgetbridge.devices.dieselbridge.DieselBridgeSampleProvider;
import nodomain.freeyourgadget.gadgetbridge.entities.DaoSession;
import nodomain.freeyourgadget.gadgetbridge.service.devices.banglejs.BangleJSDeviceSupport;

public class DieselBridgeDeviceSupport extends BangleJSDeviceSupport {

    @Override
    protected boolean useStrictInitialization() {
        return true;
    }

    @Override
    protected BangleJSSampleProvider createActivitySampleProvider(
            DaoSession session) {
        return new DieselBridgeSampleProvider(getDevice(), session);
    }
}
