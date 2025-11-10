package com.example.myapplication;

import android.app.Application;

import leakcanary.AppWatcher;
import leakcanary.LeakCanary;

public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Reduce thresholds and delay for quicker leak notifications
        AppWatcher.Config appConfig = AppWatcher.getConfig().newBuilder()
                .watchDurationMillis(1000)     // reduce wait before checking (default ~5000ms)
                .build();
        AppWatcher.setConfig(appConfig);

        // Keep default LeakCanary config; watch duration already shortened via AppWatcher
    }
}


