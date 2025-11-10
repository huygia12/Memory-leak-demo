package com.example.myapplication;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

public class HandlerActivity extends Activity {

    private final DownloadTask downloadTask = new DownloadTask();
    private final Handler handler = new TaskHandler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hello_world);
        handler.postDelayed(downloadTask, 1000 * 60 * 10);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(downloadTask);
    }

    public static void start(Context context) {
        Intent starter = new Intent(context, HandlerActivity.class);
        context.startActivity(starter);
    }

    private static class DownloadTask implements Runnable {
        @Override
        public void run() {
            Log.e("HandlerActivity", "in run()");
        }
    }

    private static class TaskHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            Log.e("HandlerActivity", "handle message");
        }
    }
}


