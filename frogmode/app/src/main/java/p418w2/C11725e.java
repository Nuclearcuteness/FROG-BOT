package p418w2;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import p060G7.C1340h;

/* renamed from: w2.e */
/* loaded from: classes.dex */
public final class C11725e extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public boolean f49593a;

    /* renamed from: b */
    public boolean f49594b;

    /* renamed from: c */
    public final /* synthetic */ C1340h f49595c;

    public C11725e(C1340h c1340h) {
        this.f49595c = c1340h;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ((Handler) this.f49595c.f4622e).post(new RunnableC11724d(this, 0));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z8) {
        if (z8) {
            return;
        }
        ((Handler) this.f49595c.f4622e).post(new RunnableC11724d(this, 1));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean hasCapability = networkCapabilities.hasCapability(16);
        boolean z8 = this.f49593a;
        C1340h c1340h = this.f49595c;
        if (z8 && this.f49594b == hasCapability) {
            if (hasCapability) {
                ((Handler) c1340h.f4622e).post(new RunnableC11724d(this, 1));
            }
        } else {
            this.f49593a = true;
            this.f49594b = hasCapability;
            ((Handler) c1340h.f4622e).post(new RunnableC11724d(this, 0));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ((Handler) this.f49595c.f4622e).post(new RunnableC11724d(this, 0));
    }
}
