package com.example.broadcastapp;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class BroadcastReceiver extends android.content.BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null && intent.getAction().equals("android.intent.action.AIRPLANE_MODE_CHANGED")) {
            boolean isAirplaneModeOn = intent.getBooleanExtra("state", false);
            String message = isAirplaneModeOn ? "Airplane mode is ON" : "Airplane mode is OFF";
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        }
    }
}
