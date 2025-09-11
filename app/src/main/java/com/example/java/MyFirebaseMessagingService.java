package com.example.java;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    private static final String TAG = "MyFirebaseMessagingService";

    @Override
    public void onMessageReceived(@NonNull RemoteMessage message) {
        Log.v(TAG,"From: "+message.getFrom());

        // check for data payload in the message
        if(!message.getData().isEmpty()){
            Log.v(TAG,"Message Data payload: "+message.getData());

            scheduleJob();
        }

        // check for notification payload in the message
        if(message.getNotification() != null){
            Log.v(TAG,"Message Notification Body: "+message.getNotification().getBody());

            if(message.getNotification().getBody() != null) {
                sendNotification(message.getNotification().getBody());

                scheduleJob();
            }
        }
    }

    @Override
    public void onNewToken(@NonNull String token) {
        Log.d(TAG,"onNewToken: "+token);
//        sendRegistrationToServer(token);

    }

    private void scheduleJob(){
        OneTimeWorkRequest workRequest = new OneTimeWorkRequest.Builder(MyWorker.class)
                .build();
        WorkManager.getInstance(this).beginWith(workRequest).enqueue();
    }

    private void sendNotification(String messageBody){
        Intent i = new Intent(this, MainActivity.class);

        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this,0, i, PendingIntent.FLAG_ONE_SHOT | PendingIntent.FLAG_IMMUTABLE);

        String channelId = getString(R.string.default_notification_channel_id);

        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        NotificationManager manager = getSystemService(NotificationManager.class);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "channelName",
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }

        // Buat notifikasi
        Notification notification = new NotificationCompat.Builder(this, channelId)
                .setContentTitle("FCM Message")
                .setContentText(messageBody)
                .setSmallIcon(R.drawable.ic_launcher_foreground) // jangan null!
                .setOngoing(true)
                .setAutoCancel(true)
                .setSound(defaultSoundUri)
                .setContentIntent(pendingIntent)
                .build();

        if(manager != null){
            manager.notify(0,notification);
        }
    }
}
