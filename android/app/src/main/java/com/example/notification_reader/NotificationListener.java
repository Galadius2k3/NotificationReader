package com.example.notification_reader;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.os.Handler;
import android.os.Looper;

import io.flutter.plugin.common.EventChannel;

public class NotificationListener extends NotificationListenerService {

    public static EventChannel.EventSink eventSink;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        // Đảm bảo eventSink đã sẵn sàng
        if (eventSink == null) {
            return;
        }

        // Lấy thông tin từ notification
        Bundle extras = sbn.getNotification().extras;
        String appName = sbn.getPackageName(); // Hoặc bạn có thể lấy tên ứng dụng dễ đọc hơn
        String title = extras.getString(Notification.EXTRA_TITLE);
        CharSequence text = extras.getCharSequence(Notification.EXTRA_TEXT);

        // Bỏ qua các notification rỗng
        if (title == null || text == null) {
            return;
        }

        // Tạo chuỗi để gửi sang Flutter
        final String notificationData = "App: " + appName + "\nTitle: " + title + "\nText: " + text.toString();

        // Gửi dữ liệu về Flutter trên UI thread
        handler.post(() -> eventSink.success(notificationData));
    }

    @Override
    public void onNotificationRemoved(StatusBarNotification sbn) {
        // Bạn có thể xử lý khi notification bị xóa ở đây nếu cần
    }
}
