package com.example.myapplication;

import android.content.Context;

public class SingletonManager {

    private static SingletonManager singleton;
    private final Context context;

    private SingletonManager(Context context) {
        this.context = context;
    }

    public static synchronized SingletonManager getInstance(Context context) {
        if (singleton == null) {
            singleton = new SingletonManager(context.getApplicationContext());
        }
        return singleton;
    }
}


