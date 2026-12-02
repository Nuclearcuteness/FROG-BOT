package p057G4;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;
import p176U5.AbstractC4802a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p322k7.C9528m0;
import p349o.AbstractC10303E;

/* renamed from: G4.z */
/* loaded from: classes3.dex */
public final class C1297z implements NsdManager.RegistrationListener {

    /* renamed from: a */
    public final /* synthetic */ String f4433a;

    public C1297z(String str) {
        this.f4433a = str;
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i8) {
        AbstractC5444k.m9028h(nsdServiceInfo, "info");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS REGISTRATION FAILED " + AbstractC4802a.m7954y(i8));
        C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.advertise_failed", AbstractC1125G.m2225d0(new C0911j("errorCode", Integer.valueOf(i8))), 8);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
        AbstractC5444k.m9028h(nsdServiceInfo, "info");
        String serviceName = nsdServiceInfo.getServiceName();
        if (serviceName == null) {
            serviceName = "";
        }
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        String str = this.f4433a;
        AbstractC1258P.m2672a(serviceName.equals(str) ? AbstractC5147m.m8443n("mDNS registered OK as \"", serviceName, "\"") : AbstractC5147m.m8445p("mDNS registered as \"", serviceName, "\" (renamed from \"", str, "\")"));
        C3057n0.m5402f(C3057n0.f11008a, "pairing", "pairing.advertised", AbstractC10303E.m16471y("name", serviceName), 8);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
        AbstractC5444k.m9028h(nsdServiceInfo, "info");
        AbstractC1258P.m2672a("mDNS unregistered");
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i8) {
        AbstractC5444k.m9028h(nsdServiceInfo, "info");
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS unregister failed " + AbstractC4802a.m7954y(i8));
    }
}
