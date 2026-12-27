// SPDX-License-Identifier: AGPL-3.0-or-later

package nodomain.freeyourgadget.gadgetbridge.service.devices.dieselbridge;

import android.content.Intent;
import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import nodomain.freeyourgadget.gadgetbridge.GBApplication;
import nodomain.freeyourgadget.gadgetbridge.model.DeviceService;
import nodomain.freeyourgadget.gadgetbridge.service.DeviceCommunicationService;
import nodomain.freeyourgadget.gadgetbridge.impl.GBDevice;
import nodomain.freeyourgadget.gadgetbridge.model.DeviceType;

/** Persistent user connection intent, independent of transient Bluetooth state. */
public final class WBridgeConnectionPolicy {
    public static final String EXTRA_AUTOMATIC = "wbridge_automatic_connect";
    private static final String KEY = "wbridge_connection_desired";
    private WBridgeConnectionPolicy() {}

    public static boolean applies(GBDevice device) {
        return device != null && device.getType() == DeviceType.DIESELBRIDGE;
    }

    public static boolean isDesired(GBDevice device) {
        return applies(device) && GBApplication.getDeviceSpecificSharedPrefs(device.getAddress()).getBoolean(KEY, true);
    }

    public static boolean shouldReconnect(GBDevice device) {
        return isDesired(device) && GBApplication.getPrefs().getAutoReconnect(device);
    }

    public static void setDesired(GBDevice device, boolean desired) {
        if (applies(device)) {
            GBApplication.getDeviceSpecificSharedPrefs(device.getAddress()).edit().putBoolean(KEY, desired).apply();
        }
    }

    public static void requestReconnect(GBDevice device) {
        if (!shouldReconnect(device)) return;
        Intent intent = new Intent(GBApplication.getContext(), DeviceCommunicationService.class);
        intent.setAction(DeviceService.ACTION_CONNECT);
        intent.putExtra(GBDevice.EXTRA_DEVICE, device);
        intent.putExtra(EXTRA_AUTOMATIC, true);
        try {
            GBApplication.getContext().startService(intent);
        } catch (IllegalStateException e) {
            Log.w("WBridgePolicy", "Background service start deferred", e);
        }
    }

    public static void restore() {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null || !adapter.isEnabled()) return;
        for (GBDevice device : GBApplication.app().getDeviceManager().getDevices()) {
            if (shouldReconnect(device)) {
                requestReconnect(device);
            }
        }
    }
}
