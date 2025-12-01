package com.example.notification_reader;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;

import androidx.annotation.NonNull;

import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

public class MainActivity extends FlutterActivity {
    private static final String NOTIFICATION_CHANNEL = "com.example.notification_reader/notifications";
    private static final String PERMISSION_CHANNEL = "com.example.notification_reader/notification_permission";

    @Override
    public void configureFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        super.configureFlutterEngine(flutterEngine);

        // --- MethodChannel for requesting permission ---
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), PERMISSION_CHANNEL)
                .setMethodCallHandler(
                        (call, result) -> {
                            if (call.method.equals("requestPermission")) {
                                Intent intent = new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS);
                                startActivity(intent);
                                result.success(null);
                            } else {
                                result.notImplemented();
                            }
                        }
                );

        // --- EventChannel for sending notifications ---
        new EventChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), NOTIFICATION_CHANNEL)
                .setStreamHandler(
                        new EventChannel.StreamHandler() {
                            @Override
                            public void onListen(Object arguments, EventChannel.EventSink events) {
                                NotificationListener.eventSink = events;
                            }

                            @Override
                            public void onCancel(Object arguments) {
                                NotificationListener.eventSink = null;
                            }
                        }
                );
    }
}
