package p101L5;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p220Z5.HandlerC5847e;
import p229a6.AbstractC6026c;

/* renamed from: L5.k */
/* loaded from: classes3.dex */
public final class HandlerC2969k extends HandlerC5847e {

    /* renamed from: a */
    public final Context f10713a;

    /* renamed from: b */
    public final /* synthetic */ C2962d f10714b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2969k(C2962d c2962d, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.f10714b = c2962d;
        this.f10713a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i8 = message.what;
        if (i8 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i8);
            return;
        }
        int i9 = C2963e.f10703a;
        C2962d c2962d = this.f10714b;
        Context context = this.f10713a;
        int m5242b = c2962d.m5242b(context, i9);
        int i10 = AbstractC2966h.f10707c;
        if (m5242b == 1 || m5242b == 2 || m5242b == 3 || m5242b == 9) {
            Intent m5241a = c2962d.m5241a(m5242b, context, "n");
            c2962d.m5238g(context, m5242b, m5241a == null ? null : PendingIntent.getActivity(context, 0, m5241a, AbstractC6026c.f24022a | 134217728));
        }
    }
}
