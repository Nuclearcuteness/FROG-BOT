package com.anilili.data.reminder;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.anilili.MainActivity;
import java.util.ArrayList;
import p082J4.AbstractC1925s;
import p082J4.C1909c;
import p082J4.C1928v;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p316k1.AbstractC8970b;
import p423w7.C11862s;

/* loaded from: classes3.dex */
public final class AiringReminderReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(intent, "intent");
        C11862s c11862s = AbstractC1925s.f6954a;
        String stringExtra = intent.getStringExtra("reminderId");
        if (stringExtra != null) {
            Iterable iterable = (Iterable) AbstractC1925s.f6956c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!AbstractC5444k.m9023c(((C1928v) obj).f6959a, stringExtra)) {
                    arrayList.add(obj);
                }
            }
            AbstractC1925s.f6956c = arrayList;
            AbstractC1925s.m3967d(arrayList);
        }
        if (Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context, "android.permission.POST_NOTIFICATIONS") == 0) {
            Context applicationContext = context.getApplicationContext();
            String stringExtra2 = intent.getStringExtra("title");
            if (stringExtra2 == null) {
                stringExtra2 = "A saved anime";
            }
            String str = stringExtra2;
            int intExtra = intent.getIntExtra("episode", 0);
            int intExtra2 = intent.getIntExtra("mediaId", 0);
            String stringExtra3 = intent.getStringExtra("cover");
            Intent intent2 = new Intent(applicationContext, (Class<?>) MainActivity.class);
            intent2.setFlags(603979776);
            intent2.putExtra("com.miruronative.extra.ROUTE", C5664j.m9465a(intExtra2, null));
            AbstractC7635F.m13243x(AbstractC7635F.m13221b(AbstractC7655P.f31476b), null, null, new C1909c(intExtra, intExtra2, null, PendingIntent.getActivity(applicationContext, intExtra2, intent2, 201326592), goAsync(), applicationContext, str, stringExtra3), 3);
        }
    }
}
