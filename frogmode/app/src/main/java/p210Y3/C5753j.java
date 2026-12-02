package p210Y3;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p166T3.C4521v;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: Y3.j */
/* loaded from: classes3.dex */
public final class C5753j extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public static final C5753j f22771a = new C5753j();

    /* renamed from: b */
    public static final Object f22772b = new Object();

    /* renamed from: c */
    public static final LinkedHashMap f22773c = new LinkedHashMap();

    /* renamed from: d */
    public static NetworkCapabilities f22774d;

    /* renamed from: e */
    public static boolean f22775e;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean canBeSatisfiedBy;
        AbstractC5444k.m9028h(network, "network");
        AbstractC5444k.m9028h(networkCapabilities, "networkCapabilities");
        C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f22772b) {
            try {
                f22774d = networkCapabilities;
                for (Map.Entry entry : f22773c.entrySet()) {
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) entry.getKey();
                    canBeSatisfiedBy = ((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities);
                    interfaceC5042c.mo350c(canBeSatisfiedBy ? C5744a.f22754a : new C5745b(7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        AbstractC5444k.m9028h(network, "network");
        C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController onLost callback");
        synchronized (f22772b) {
            f22774d = null;
            Iterator it = f22773c.keySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC5042c) it.next()).mo350c(new C5745b(7));
            }
        }
    }
}
