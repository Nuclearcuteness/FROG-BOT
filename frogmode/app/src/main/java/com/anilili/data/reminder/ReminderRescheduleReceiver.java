package com.anilili.data.reminder;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p082J4.AbstractC1913g;
import p082J4.AbstractC1922p;
import p082J4.AbstractC1925s;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public final class ReminderRescheduleReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(intent, "intent");
        if (AbstractC5444k.m9023c(intent.getAction(), "android.intent.action.BOOT_COMPLETED") || AbstractC5444k.m9023c(intent.getAction(), "android.intent.action.MY_PACKAGE_REPLACED")) {
            AbstractC1925s.m3966c(context);
            AbstractC1913g.m3950b(context);
            AbstractC1922p.m3962b(context);
        }
    }
}
