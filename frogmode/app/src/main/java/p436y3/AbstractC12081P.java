package p436y3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: y3.P */
/* loaded from: classes3.dex */
public abstract class AbstractC12081P {
    /* renamed from: a */
    public static void m19285a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, int i8) {
        context.registerReceiver(broadcastReceiver, intentFilter, null, handler, i8);
    }
}
