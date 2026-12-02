package p279g2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p029D2.C0575p;
import p055G2.RunnableC1218c;
import p199X1.C5614D;

/* renamed from: g2.b */
/* loaded from: classes3.dex */
public final class C7426b extends BroadcastReceiver {

    /* renamed from: a */
    public final SurfaceHolderCallbackC7397A f30546a;

    /* renamed from: b */
    public final C5614D f30547b;

    /* renamed from: c */
    public final /* synthetic */ C0575p f30548c;

    public C7426b(C0575p c0575p, C5614D c5614d, SurfaceHolderCallbackC7397A surfaceHolderCallbackC7397A) {
        this.f30548c = c0575p;
        this.f30547b = c5614d;
        this.f30546a = surfaceHolderCallbackC7397A;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f30547b.m9245f(new RunnableC1218c(22, this));
        }
    }
}
