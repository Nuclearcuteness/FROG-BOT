package p210Y3;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.gms.internal.cast.C6765x;
import p166T3.C4521v;
import p184V4.C5000n1;
import p195W6.AbstractC5444k;

/* renamed from: Y3.d */
/* loaded from: classes3.dex */
public final class C5747d extends ConnectivityManager.NetworkCallback {

    /* renamed from: c */
    public static final /* synthetic */ int f22756c = 0;

    /* renamed from: a */
    public final /* synthetic */ int f22757a = 0;

    /* renamed from: b */
    public final Object f22758b;

    public C5747d(C6765x c6765x) {
        this.f22758b = c6765x;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f22757a) {
            case 1:
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f22757a) {
            case 0:
                AbstractC5444k.m9028h(network, "network");
                AbstractC5444k.m9028h(networkCapabilities, "networkCapabilities");
                C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
                ((C5000n1) this.f22758b).mo350c(C5744a.f22754a);
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        switch (this.f22757a) {
            case 1:
                ((C6765x) this.f22758b).m12065b(network, linkProperties);
                break;
            default:
                super.onLinkPropertiesChanged(network, linkProperties);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f22757a) {
            case 0:
                AbstractC5444k.m9028h(network, "network");
                C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController onLost callback");
                ((C5000n1) this.f22758b).mo350c(new C5745b(7));
                return;
            default:
                C6765x c6765x = (C6765x) this.f22758b;
                synchronized (c6765x.f27193h) {
                    try {
                        if (c6765x.f27189d != null && c6765x.f27190e != null) {
                            C6765x.f27185j.m3977b("the network is lost", new Object[0]);
                            if (c6765x.f27190e.remove(network)) {
                                c6765x.f27189d.remove(network);
                            }
                            c6765x.m12066c();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        switch (this.f22757a) {
            case 1:
                C6765x c6765x = (C6765x) this.f22758b;
                synchronized (c6765x.f27193h) {
                    if (c6765x.f27189d != null && c6765x.f27190e != null) {
                        C6765x.f27185j.m3977b("all networks are unavailable.", new Object[0]);
                        c6765x.f27189d.clear();
                        c6765x.f27190e.clear();
                        c6765x.m12066c();
                        return;
                    }
                    return;
                }
            default:
                super.onUnavailable();
                return;
        }
    }

    public C5747d(C5000n1 c5000n1) {
        this.f22758b = c5000n1;
    }

    /* renamed from: a */
    private final void m9548a(Network network) {
    }
}
