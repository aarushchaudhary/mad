package com.captainrex.a10secondtimer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(
                context,
                R.string.broadcast_received,
                Toast.LENGTH_LONG
        ).show();
    }
}