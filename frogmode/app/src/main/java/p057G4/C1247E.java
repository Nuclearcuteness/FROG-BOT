package p057G4;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.util.ArrayList;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;
import p176U5.AbstractC4802a;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;

/* renamed from: G4.E */
/* loaded from: classes3.dex */
public final class C1247E implements NsdManager.DiscoveryListener {

    /* renamed from: a */
    public final /* synthetic */ C1248F f4315a;

    public C1247E(C1248F c1248f) {
        this.f4315a = c1248f;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
        AbstractC5444k.m9028h(str, "serviceType");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS browsing ".concat(str));
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        AbstractC5444k.m9028h(str, "serviceType");
        AbstractC1258P.m2672a("mDNS browsing stopped");
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        AbstractC5444k.m9028h(nsdServiceInfo, "info");
        String serviceName = nsdServiceInfo.getServiceName();
        if (serviceName == null) {
            serviceName = "";
        }
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS found \"" + serviceName + "\" — resolving");
        C1248F c1248f = this.f4315a;
        AbstractC7635F.m13243x(c1248f.f4316a, null, null, new C1246D(c1248f, serviceName, nsdServiceInfo, null), 3);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        AbstractC5444k.m9028h(nsdServiceInfo, "info");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        String serviceName = nsdServiceInfo.getServiceName();
        if (serviceName == null) {
            serviceName = "";
        }
        AbstractC1258P.m2672a("mDNS lost \"" + serviceName + "\"");
        C9528m0 c9528m02 = this.f4315a.f4319d;
        Iterable iterable = (Iterable) c9528m02.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC5444k.m9023c(((C1285n) obj).f4404a, nsdServiceInfo.getServiceName())) {
                arrayList.add(obj);
            }
        }
        c9528m02.getClass();
        c9528m02.m15773k(null, arrayList);
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i8) {
        AbstractC5444k.m9028h(str, "serviceType");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS BROWSE FAILED " + AbstractC4802a.m7954y(i8));
        C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.discovery_failed", AbstractC1125G.m2225d0(new C0911j("errorCode", Integer.valueOf(i8))), 8);
        this.f4315a.m2660b();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i8) {
        AbstractC5444k.m9028h(str, "serviceType");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS stop failed " + AbstractC4802a.m7954y(i8));
    }
}
