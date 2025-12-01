import 'package:flutter/services.dart';

class NotificationService {
  // EventChannel để nhận dữ liệu notification từ native
  static const _notificationChannel =
      EventChannel('com.example.notification_reader/notifications');

  // MethodChannel để gửi yêu cầu xin quyền
  static const _permissionChannel =
      MethodChannel('com.example.notification_reader/notification_permission');

  // Stream trả về dữ liệu notification
  Stream<String> get notificationStream {
    return _notificationChannel
        .receiveBroadcastStream()
        .map((dynamic event) => event.toString());
  }

  // Gửi yêu cầu mở màn hình cài đặt quyền
  Future<void> requestNotificationPermission() async {
    try {
      await _permissionChannel.invokeMethod('requestPermission');
    } on PlatformException catch (e) {
      print("Failed to request permission: '${e.message}'.");
    }
  }
}
