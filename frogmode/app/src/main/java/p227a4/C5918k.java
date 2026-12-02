package p227a4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p247c4.C6507p;

/* renamed from: a4.k */
/* loaded from: classes3.dex */
public final class C5918k extends AbstractC5912e {

    /* renamed from: g */
    public final ConnectivityManager f23371g;

    public C5918k(Context context, C6507p c6507p) {
        super(context, c6507p);
        Object systemService = ((Context) this.f23363b).getSystemService("connectivity");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f23371g = (ConnectivityManager) systemService;
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: c */
    public final Object mo9783c() {
        return AbstractC5917j.m9792a(this.f23371g);
    }

    @Override // p227a4.AbstractC5912e
    /* renamed from: g */
    public final IntentFilter mo9784g() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // p227a4.AbstractC5912e
    /* renamed from: h */
    public final void mo9785h(Intent intent) {
        if (AbstractC5444k.m9023c(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            C4521v.m7575e().m7577a(AbstractC5917j.f23370a, "Network broadcast received");
            m9791d(AbstractC5917j.m9792a(this.f23371g));
        }
    }
}
