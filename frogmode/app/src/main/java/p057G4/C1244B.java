package p057G4;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import p176U5.AbstractC4802a;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p322k7.C9528m0;

/* renamed from: G4.B */
/* loaded from: classes3.dex */
public final class C1244B implements NsdManager.ResolveListener {

    /* renamed from: a */
    public final /* synthetic */ String f4305a;

    /* renamed from: b */
    public final /* synthetic */ C7691l f4306b;

    public C1244B(String str, C7691l c7691l) {
        this.f4305a = str;
        this.f4306b = c7691l;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i8) {
        AbstractC5444k.m9028h(nsdServiceInfo, "failed");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("RESOLVE FAILED for \"" + this.f4305a + "\": " + AbstractC4802a.m7954y(i8));
        C7691l c7691l = this.f4306b;
        if (c7691l.m13314z()) {
            c7691l.mo623k(null);
        }
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        AbstractC5444k.m9028h(nsdServiceInfo, "resolved");
        C7691l c7691l = this.f4306b;
        if (c7691l.m13314z()) {
            c7691l.mo623k(nsdServiceInfo);
        }
    }
}
