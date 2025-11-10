package com.example.myapplication;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.TextView;

import leakcanary.AppWatcher;

public class AsyncTaskActivity extends Activity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hello_world);
        textView = findViewById(R.id.text_view);
        new DownloadTask().execute();
    }

    public static void start(Context context) {
        Intent starter = new Intent(context, AsyncTaskActivity.class);
        context.startActivity(starter);
    }

    public void updateText() {
        textView.setText(R.string.hello);
    }

    @SuppressLint("StaticFieldLeak")
    private class DownloadTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... params) {
            // Make the task live longer so multiple rotations stack multiple retained Activities
            SystemClock.sleep(1000 * 60);
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            try {
                updateText();
            } catch (Exception e) {
                // do nothing
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Manually tell LeakCanary to watch this Activity to ensure detection
        AppWatcher.INSTANCE.getObjectWatcher().expectWeaklyReachable(this, "AsyncTaskActivity destroyed");
    }
}


