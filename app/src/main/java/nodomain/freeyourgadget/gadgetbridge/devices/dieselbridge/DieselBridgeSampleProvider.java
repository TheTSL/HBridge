package nodomain.freeyourgadget.gadgetbridge.devices.dieselbridge;

import java.util.List;

import nodomain.freeyourgadget.gadgetbridge.devices.banglejs.BangleJSSampleProvider;
import nodomain.freeyourgadget.gadgetbridge.entities.BangleJSActivitySample;
import nodomain.freeyourgadget.gadgetbridge.entities.DaoSession;
import nodomain.freeyourgadget.gadgetbridge.impl.GBDevice;
import nodomain.freeyourgadget.gadgetbridge.model.ActivitySample;

public class DieselBridgeSampleProvider extends BangleJSSampleProvider {

    public DieselBridgeSampleProvider(GBDevice device, DaoSession session) {
        super(device, session);
    }

    @Override
    public synchronized void upsertSample(BangleJSActivitySample sample) {
        final int timestamp = sample.getTimestamp();

        final List<BangleJSActivitySample> existing =
                getGBActivitySamples(timestamp, timestamp);

        for (BangleJSActivitySample current : existing) {
            if (current.getTimestamp() != timestamp) {
                continue;
            }

            if (sample.getHeartRate() > 0) {
                current.setHeartRate(sample.getHeartRate());
            }

            if (sample.getSteps() > 0) {
                current.setSteps(sample.getSteps());
            }

            if (sample.getRawIntensity() != ActivitySample.NOT_MEASURED) {
                current.setRawIntensity(sample.getRawIntensity());
            }

            addGBActivitySample(current);
            return;
        }

        addGBActivitySample(sample);
    }
}
