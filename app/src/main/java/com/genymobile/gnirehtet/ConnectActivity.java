package com.genymobile.gnirehtet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

public class ConnectActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.VERTICAL);
        addButton(controls, "Connect", GnirehtetActivity.ACTION_GNIREHTET_START);
        addButton(controls, "Disconnect", GnirehtetActivity.ACTION_GNIREHTET_STOP);
        setContentView(controls);
    }

    private void addButton(LinearLayout controls, String label, String action) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(view -> startActivity(
                new Intent(this, GnirehtetActivity.class).setAction(action)));
        controls.addView(button);
    }
}
