package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import p014B5.AbstractC0362a;
import p091K4.RunnableC2383c5;
import p335m2.C10127h;
import p373q5.C10712i;
import p373q5.C10717n;
import p396t3.RunnableC11087k0;
import p429x5.C11897g;

/* loaded from: classes3.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f26604a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i8 = intent.getExtras().getInt("attemptNumber");
        C10717n.m17194b(context);
        C10127h m17192a = C10712i.m17192a();
        m17192a.m16226G(queryParameter);
        m17192a.f43376p = AbstractC0362a.m866b(intValue);
        if (queryParameter2 != null) {
            m17192a.f43375o = Base64.decode(queryParameter2, 0);
        }
        C11897g c11897g = C10717n.m17193a().f45643d;
        C10712i m16238p = m17192a.m16238p();
        RunnableC2383c5 runnableC2383c5 = new RunnableC2383c5(2);
        c11897g.getClass();
        c11897g.f50292e.execute(new RunnableC11087k0(c11897g, m16238p, i8, runnableC2383c5));
    }
}
