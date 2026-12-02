package p109M4;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.Map;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p210Y3.C5751h;
import p227a4.AbstractC5917j;
import p227a4.C5916i;
import p247c4.C6491A;

/* renamed from: M4.v0 */
/* loaded from: classes.dex */
public final class C3073v0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ int f11063a;

    /* renamed from: b */
    public final /* synthetic */ Object f11064b;

    public /* synthetic */ C3073v0(int i8, Object obj) {
        this.f11063a = i8;
        this.f11064b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f11063a) {
            case 0:
                AbstractC5444k.m9028h(network, "network");
                C3057n0.m5402f(C3057n0.f11008a, "network", "default.available", null, 12);
                break;
            case 1:
            default:
                super.onAvailable(network);
                break;
            case 2:
                C6491A.m11264b((C6491A) this.f11064b, network, true);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f11063a) {
            case 0:
                AbstractC5444k.m9028h(network, "network");
                AbstractC5444k.m9028h(networkCapabilities, "capabilities");
                ((C3075w0) this.f11064b).getClass();
                Map m2226e0 = AbstractC1125G.m2226e0(new C0911j("transport", networkCapabilities.hasTransport(4) ? "vpn" : networkCapabilities.hasTransport(3) ? "ethernet" : networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(0) ? "cellular" : networkCapabilities.hasTransport(2) ? "bluetooth" : "other"), new C0911j("validated", Boolean.valueOf(networkCapabilities.hasCapability(16))), new C0911j("metered", Boolean.valueOf(!networkCapabilities.hasCapability(11))), new C0911j("captivePortal", Boolean.valueOf(networkCapabilities.hasCapability(17))), new C0911j("vpn", Boolean.valueOf(networkCapabilities.hasTransport(4))), new C0911j("downKbps", Integer.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps())), new C0911j("upKbps", Integer.valueOf(networkCapabilities.getLinkUpstreamBandwidthKbps())));
                if (!m2226e0.equals(C3075w0.f11067c)) {
                    C3075w0.f11067c = m2226e0;
                    C3057n0.m5402f(C3057n0.f11008a, "network", "default.capabilities_changed", m2226e0, 8);
                    break;
                }
                break;
            case 1:
                AbstractC5444k.m9028h(network, "network");
                AbstractC5444k.m9028h(networkCapabilities, "capabilities");
                C4521v.m7575e().m7577a(AbstractC5917j.f23370a, "Network capabilities changed: " + networkCapabilities);
                int i8 = Build.VERSION.SDK_INT;
                C5916i c5916i = (C5916i) this.f11064b;
                c5916i.m9791d(i8 >= 28 ? new C5751h(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)) : AbstractC5917j.m9792a(c5916i.f23368f));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLosing(Network network, int i8) {
        switch (this.f11063a) {
            case 0:
                AbstractC5444k.m9028h(network, "network");
                C3057n0.m5402f(C3057n0.f11008a, "network", "default.losing", AbstractC1125G.m2225d0(new C0911j("maxMsToLive", Integer.valueOf(i8))), 8);
                break;
            default:
                super.onLosing(network, i8);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f11063a) {
            case 0:
                AbstractC5444k.m9028h(network, "network");
                C3075w0.f11067c = null;
                C3057n0.m5402f(C3057n0.f11008a, "network", "default.lost", null, 12);
                break;
            case 1:
                AbstractC5444k.m9028h(network, "network");
                C4521v.m7575e().m7577a(AbstractC5917j.f23370a, "Network connection lost");
                C5916i c5916i = (C5916i) this.f11064b;
                c5916i.m9791d(AbstractC5917j.m9792a(c5916i.f23368f));
                break;
            default:
                C6491A.m11264b((C6491A) this.f11064b, network, false);
                break;
        }
    }
}
