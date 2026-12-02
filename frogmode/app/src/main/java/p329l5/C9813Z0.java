package p329l5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import p195W6.AbstractC5444k;
import p313j7.InterfaceC8960r;

/* renamed from: l5.Z0 */
/* loaded from: classes3.dex */
public final class C9813Z0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC8960r f41659a;

    /* renamed from: b */
    public final /* synthetic */ ConnectivityManager f41660b;

    public C9813Z0(InterfaceC8960r interfaceC8960r, ConnectivityManager connectivityManager) {
        this.f41659a = interfaceC8960r;
        this.f41660b = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        AbstractC5444k.m9028h(network, "network");
        C9823a1.m16014s(this.f41659a, this.f41660b);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        AbstractC5444k.m9028h(network, "network");
        AbstractC5444k.m9028h(networkCapabilities, "capabilities");
        C9823a1.m16014s(this.f41659a, this.f41660b);
    }
}
