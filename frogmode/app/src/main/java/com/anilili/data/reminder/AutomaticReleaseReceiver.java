package com.anilili.data.reminder;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.anilili.MainActivity;
import java.util.ArrayList;
import p082J4.AbstractC1913g;
import p082J4.AbstractC1915i;
import p082J4.AbstractC1922p;
import p082J4.C1914h;
import p082J4.C1921o;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p316k1.AbstractC8970b;
import p423w7.C11862s;

/* loaded from: classes3.dex */
public final class AutomaticReleaseReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(intent, "intent");
        C11862s c11862s = AbstractC1913g.f6917a;
        String stringExtra = intent.getStringExtra("releaseId");
        if (stringExtra != null && AbstractC1913g.f6918b != null) {
            synchronized (AbstractC1913g.f6919c) {
                try {
                    Iterable iterable = (Iterable) AbstractC1913g.f6920d;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : iterable) {
                        if (!AbstractC5444k.m9023c(((C1921o) obj).f6938a, stringExtra)) {
                            arrayList.add(obj);
                        }
                    }
                    AbstractC1913g.f6920d = arrayList;
                    AbstractC1913g.m3952d(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        AbstractC1922p.m3962b(context);
        if (Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context, "android.permission.POST_NOTIFICATIONS") == 0) {
            Context applicationContext = context.getApplicationContext();
            int intExtra = intent.getIntExtra("mediaId", 0);
            int intExtra2 = intent.getIntExtra("episode", 0);
            String stringExtra2 = intent.getStringExtra("title");
            if (stringExtra2 == null) {
                stringExtra2 = "A saved anime";
            }
            String str = stringExtra2;
            String stringExtra3 = intent.getStringExtra("cover");
            AbstractC5444k.m9025e(applicationContext);
            if (AbstractC1915i.m3956a(applicationContext, intExtra, intExtra2, "local_alarm")) {
                Intent intent2 = new Intent(applicationContext, (Class<?>) MainActivity.class);
                intent2.setFlags(603979776);
                intent2.putExtra("com.miruronative.extra.ROUTE", C5664j.m9465a(intExtra, null));
                AbstractC7635F.m13243x(AbstractC7635F.m13221b(AbstractC7655P.f31476b), null, null, new C1914h(intExtra2, intExtra, null, PendingIntent.getActivity(applicationContext, intExtra, intent2, 201326592), goAsync(), applicationContext, str, stringExtra3), 3);
            }
        }
    }
}
