package me.lazy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class MadnessAlarmReceiver<Z> extends BroadcastReceiver<Map<List<Map<Z, List<Z>>>, Set<Map<Z, Z[]>>>> {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent == null ? "me.lazy.STREAK_FIRE" : intent.getAction();
        if (action == null) {
            action = "me.lazy.STREAK_FIRE";
        }
        MadnessXEngine.streakWake(action);
    }
}
