package com.example.notificationexample;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

public class MainActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "My_channel";
    private static final int NOTIFICATION_ID = 100;
    private static final int REQ_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ✅ Load drawable safely
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.baseline_circle_notifications_24, null);
        Bitmap largeIcon = ((BitmapDrawable) drawable).getBitmap();

        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        Notification notification;

        Intent iNotify = new Intent(getApplicationContext(), MainActivity.class);
        iNotify.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pi = PendingIntent.getActivity(
                this,
                REQ_CODE,
                iNotify,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // ✅ Big Picture Style
        Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle()
                .bigPicture(((BitmapDrawable) ResourcesCompat.getDrawable(getResources(),
                        R.drawable.baseline_circle_notifications_24, null)).getBitmap())
                .bigLargeIcon(largeIcon)
                .setBigContentTitle("Image sent by Ali")
                .setSummaryText("Image Message");

        // ✅ Inbox Style (optional alternative)
        Notification.InboxStyle inboxStyle = new Notification.InboxStyle()
                .addLine("A").addLine("B").addLine("C").addLine("D").addLine("E")
                .addLine("F").addLine("G").addLine("H").addLine("I").addLine("J")
                .setBigContentTitle("Full Message")
                .setSummaryText("Message from Ali");

        // ✅ Notification for Android 8.0 (Oreo) and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "New Channel",
                    NotificationManager.IMPORTANCE_HIGH
            );
            nm.createNotificationChannel(channel);

            notification = new Notification.Builder(this, CHANNEL_ID)
                    .setLargeIcon(largeIcon)
                    .setSmallIcon(R.drawable.baseline_circle_notifications_24)
                    .setContentTitle("New Message")
                    .setContentText("New Message from Ali")
                    .setContentIntent(pi)
                    .setStyle(bigPictureStyle) // Or use inboxStyle if you want
                    .setOngoing(true)
                    .build();

        } else {
            // ✅ For Android versions below 8.0
            notification = new Notification.Builder(this)
                    .setLargeIcon(largeIcon)
                    .setSmallIcon(R.drawable.baseline_circle_notifications_24)
                    .setContentTitle("New Message")
                    .setContentText("New Message from Ali")
                    .setContentIntent(pi)
                    .setStyle(bigPictureStyle)
                    .setOngoing(true)
                    .build();
        }

        nm.notify(NOTIFICATION_ID, notification);
    }
}
