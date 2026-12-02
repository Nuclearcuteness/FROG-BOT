package p118N5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p095L.C2770w;

/* renamed from: N5.t */
/* loaded from: classes3.dex */
public final class C3200t extends BroadcastReceiver {

    /* renamed from: a */
    public Context f11556a;

    /* renamed from: b */
    public final C2770w f11557b;

    public C3200t(C2770w c2770w) {
        this.f11557b = c2770w;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            Object obj = this.f11557b.f9799o;
            throw null;
        }
    }
}
