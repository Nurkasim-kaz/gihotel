package com.example.hotel;

import android.content.Context;
import android.util.Log;

public final class Telemetry {
    private static final String TAG = "CitrusHotel";

    private Telemetry() {
    }

    public static void logEvent(Context context, String event, String detail) {
        Log.i(TAG, event + ": " + detail);
    }
}
