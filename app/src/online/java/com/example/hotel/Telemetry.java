package com.example.hotel;

import android.content.Context;
import android.os.Bundle;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

public final class Telemetry {
    private Telemetry() {
    }

    public static void logEvent(Context context, String event, String detail) {
        Bundle b = new Bundle();
        b.putString("detail", detail);
        FirebaseAnalytics.getInstance(context).logEvent(event, b);
        FirebaseCrashlytics.getInstance().log(event + ": " + detail);
    }
}
