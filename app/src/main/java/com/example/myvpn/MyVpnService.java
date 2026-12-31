package com.example.myvpn;

import android.content.Intent;
import android.net.VpnService;
import android.os.ParcelFileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

public class MyVpnService extends VpnService {
    private ParcelFileDescriptor vpnInterface;
    private Thread thread;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (vpnInterface == null) {
            Builder builder = new Builder();
            builder.setSession("MyVPN");
            builder.addAddress("10.0.0.2", 32);
            builder.addDnsServer("8.8.8.8");
            builder.addRoute("0.0.0.0", 0);
            vpnInterface = builder.establish();

            thread = new Thread(() -> {
                try {
                    FileInputStream in = new FileInputStream(vpnInterface.getFileDescriptor());
                    byte[] buffer = new byte[32767];
                    while (!Thread.interrupted()) {
                        int length = in.read(buffer);
                        if (length <= 0) break;
                    }
                } catch (IOException e) {
                }
            });
            thread.start();
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        if (thread != null) thread.interrupt();
        try {
            if (vpnInterface != null) vpnInterface.close();
        } catch (IOException e) {
        }
        vpnInterface = null;
        super.onDestroy();
    }
}
