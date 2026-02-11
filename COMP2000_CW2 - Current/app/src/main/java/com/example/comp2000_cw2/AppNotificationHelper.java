package com.example.comp2000_cw2;

import static android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class AppNotificationHelper {

    private NotificationManager notificationManager;

    private static final String GUEST_CHANNEL_ID = "guest_reservations";
    private static final String STAFF_CHANNEL_ID = "staff_alerts";

    // Notification IDs
    private static final int GUEST_BOOKING_CONFIRMED = 1001;
    private static final int GUEST_BOOKING_MODIFIED = 1002;
    private static final int GUEST_BOOKING_CANCELLED = 1003;

    private static final int STAFF_NEW_RESERVATION = 2001;

    private static final int STAFF_CANCEL_RESERVATION = 2002;

    private Context context;

    // Constructor
    public AppNotificationHelper(Context context) {
        this.context = context;
        notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        createNotificationChannels();
        }

    // Method to create notification channels
    public void createNotificationChannels() {
        if (Build.VERSION.SDK_INT>= Build.VERSION_CODES.O) {

            // Guest Channel
            NotificationChannel guestChannel = new NotificationChannel(
                    GUEST_CHANNEL_ID,
                    "Reservation Updates",
                    NotificationManager.IMPORTANCE_HIGH
            );
            guestChannel.setDescription("Notifications about user guest updates");
            guestChannel.enableVibration(true);

            // Staff Notification channel
            NotificationChannel staffChannel = new NotificationChannel(
                    STAFF_CHANNEL_ID,
                    "Reservation Alerts",
                    NotificationManager.IMPORTANCE_HIGH
            );
            staffChannel.setDescription("Notifications for staff about new reservations");
            staffChannel.enableVibration(true);

            if (notificationManager != null) {
                notificationManager.createNotificationChannel(guestChannel);
                notificationManager.createNotificationChannel(staffChannel);
            }
        }



    }

    public void sendNotifs(Context context, Intent intent, int notifId, String title, String text, int priority, String channelID){

        NotificationCompat.Builder builder= new NotificationCompat.Builder(
                context, channelID);

        builder.setSmallIcon(R.drawable.circle_notifications_48dp_000000_fill0_wght400_grad0_opsz48)
                .setContentTitle(title)
                .setContentText(text)
                .setAutoCancel(true)
                .setPriority(priority);

        intent.setFlags(FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                notifId,
                intent,
                PendingIntent.FLAG_IMMUTABLE
        );
        builder.setContentIntent(pendingIntent);

        // Show the notification
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        try {
            notificationManager.notify(notifId, builder.build());
        } catch (SecurityException e) {
            Log.d("Notification Error:", "Notification couldn't show");
        }
    }

    // Methods for different notifications
    void notifyGuestConfirmed() {

        Intent intent = new Intent(context, GuestReservationsActivity.class);

        sendNotifs(context,intent, GUEST_BOOKING_CONFIRMED, "Reservation Updates", "Your Reservation has been confirmed!", 1, GUEST_CHANNEL_ID);
    }

    void notifyGuestModified() {

        Intent intent = new Intent(context, ViewResGuestActivity.class);

        sendNotifs(context,intent, GUEST_BOOKING_MODIFIED, "Reservation Updates","Your reservation has been modified",1 , GUEST_CHANNEL_ID);
    }

    void notifyGuestCancelled() {

        Intent intent = new Intent(context, StaffReservationActivity.class);

        sendNotifs(context,intent, GUEST_BOOKING_CANCELLED, "Reservation Cancellation", "Your reservation has been cancelled", 1, GUEST_CHANNEL_ID);
    }

    void notifyStaffAlert() {

       Intent intent = new Intent(context, ViewResStaffActivity.class);

        sendNotifs(context,intent, STAFF_NEW_RESERVATION, "Reservation Alerts", "A reservation has been made", 1, STAFF_CHANNEL_ID);
    }

    void notifyStaffCancel() {
        Intent intent = new Intent(context, StaffReservationActivity.class);

        sendNotifs(context, intent, STAFF_CANCEL_RESERVATION, "Reservation Update", "A reservation has been cancelled", 1, STAFF_CHANNEL_ID);
    }
}
