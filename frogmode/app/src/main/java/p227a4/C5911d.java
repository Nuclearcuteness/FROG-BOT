package p227a4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p060G7.C1340h;
import p195W6.AbstractC5444k;

/* renamed from: a4.d */
/* loaded from: classes.dex */
public final class C5911d extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ int f23358a;

    /* renamed from: b */
    public final /* synthetic */ Object f23359b;

    public /* synthetic */ C5911d(int i8, Object obj) {
        this.f23358a = i8;
        this.f23359b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f23358a) {
            case 0:
                AbstractC5444k.m9028h(context, "context");
                AbstractC5444k.m9028h(intent, "intent");
                ((AbstractC5912e) this.f23359b).mo9785h(intent);
                break;
            default:
                if (!isInitialStickyBroadcast()) {
                    ((C1340h) this.f23359b).m2818i();
                    break;
                }
                break;
        }
    }
}
