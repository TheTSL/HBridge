package nodomain.freeyourgadget.gadgetbridge.devices.dieselbridge;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;

import nodomain.freeyourgadget.gadgetbridge.R;
import nodomain.freeyourgadget.gadgetbridge.devices.SampleProvider;
import nodomain.freeyourgadget.gadgetbridge.devices.banglejs.BangleJSCoordinator;
import nodomain.freeyourgadget.gadgetbridge.entities.DaoSession;
import nodomain.freeyourgadget.gadgetbridge.impl.GBDevice;
import nodomain.freeyourgadget.gadgetbridge.model.ActivitySample;
import nodomain.freeyourgadget.gadgetbridge.service.DeviceSupport;
import nodomain.freeyourgadget.gadgetbridge.service.devices.dieselbridge.DieselBridgeDeviceSupport;

public class DieselBridgeCoordinator extends BangleJSCoordinator {

    @Override
    protected Pattern getSupportedDeviceName() {
        return Pattern.compile(
                Pattern.quote(DieselBridgeConstants.LEGACY_NAME)
                + "|"
                + Pattern.quote(DieselBridgeConstants.DEVICE_NAME)
        );
    }

    @Override
    public String getManufacturer() {
        return "DieselBridge";
    }

    @Override
    public int getDeviceNameResource() {
        return R.string.devicetype_dieselbridge;
    }

    @NonNull
    @Override
    public Class<? extends DeviceSupport> getDeviceSupportClass() {
        return DieselBridgeDeviceSupport.class;
    }

    @Override
    public SampleProvider<? extends ActivitySample> getSampleProvider(
            GBDevice device, DaoSession session) {
        return new DieselBridgeSampleProvider(device, session);
    }
}
