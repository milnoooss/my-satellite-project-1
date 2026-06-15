package nl.xservices.plugins;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class ShareChooserPendingIntent extends BroadcastReceiver {
    public static String chosenComponent = null;

    public void onReceive(Context context, Intent intent) {
        if (intent.getExtras() != null) {
            chosenComponent = intent.getExtras().get("android.intent.extra.CHOSEN_COMPONENT").toString();
        }
    }
}
