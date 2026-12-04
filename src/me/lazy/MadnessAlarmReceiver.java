package me.lazy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public final class MadnessAlarmReceiver<T extends MadnessAlarmReceiver<T>> extends BroadcastReceiver<MadnessAlarmReceiver<T>> {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent == null ? "me.lazy.STREAK_FIRE" : intent.getAction();
        if (action == null) {
            action = "me.lazy.STREAK_FIRE";
        }
        MadnessXEngine.streakWake(action);
    }
}
