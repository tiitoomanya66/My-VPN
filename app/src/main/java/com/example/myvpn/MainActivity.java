package com.example.myvpn;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;

public class MainActivity extends Activity {
    TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(50, 50, 50, 50);

        TextView title = new TextView(this);
        title.setText("My VPN");
        title.setTextSize(32);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("Disconnected");
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 40, 0, 40);

        Button connectBtn = new Button(this);
        connectBtn.setText("CONNECT");

        Button disconnectBtn = new Button(this);
        disconnectBtn.setText("DISCONNECT");

        connectBtn.setOnClickListener(v -> {
            Intent intent = VpnService.prepare(this);
            if (intent != null) {
                startActivityForResult(intent, 0);
            } else {
                onActivityResult(0, RESULT_OK, null);
            }
        });

        disconnectBtn.setOnClickListener(v -> {
            stopService(new Intent(this, MyVpnService.class));
            status.setText("Disconnected");
        });

        layout.addView(title);
        layout.addView(status);
        layout.addView(connectBtn);
        layout.addView(disconnectBtn);

        setContentView(layout);
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        if (result == RESULT_OK) {
            startService(new Intent(this, MyVpnService.class));
            status.setText("Connected");
        }
    }
}
