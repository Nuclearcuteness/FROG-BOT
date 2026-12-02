package p227a4;

import android.content.Context;
import android.net.ConnectivityManager;
import p109M4.C3073v0;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p247c4.C6507p;

/* renamed from: a4.i */
/* loaded from: classes.dex */
public final class C5916i extends AbstractC5914g {

    /* renamed from: f */
    public final ConnectivityManager f23368f;

    /* renamed from: g */
    public final C3073v0 f23369g;

    public C5916i(Context context, C6507p c6507p) {
        super(context, c6507p);
        Object systemService = ((Context) this.f23363b).getSystemService("connectivity");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f23368f = (ConnectivityManager) systemService;
        this.f23369g = new C3073v0(1, this);
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: c */
    public final Object mo9783c() {
        return AbstractC5917j.m9792a(this.f23368f);
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: e */
    public final void mo9788e() {
        try {
            C4521v.m7575e().m7577a(AbstractC5917j.f23370a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f23368f;
            C3073v0 c3073v0 = this.f23369g;
            AbstractC5444k.m9028h(connectivityManager, "<this>");
            AbstractC5444k.m9028h(c3073v0, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(c3073v0);
        } catch (IllegalArgumentException e3) {
            C4521v.m7575e().m7580d(AbstractC5917j.f23370a, "Received exception while registering network callback", e3);
        } catch (SecurityException e8) {
            C4521v.m7575e().m7580d(AbstractC5917j.f23370a, "Received exception while registering network callback", e8);
        }
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: f */
    public final void mo9789f() {
        try {
            C4521v.m7575e().m7577a(AbstractC5917j.f23370a, "Unregistering network callback");
            ConnectivityManager connectivityManager = this.f23368f;
            C3073v0 c3073v0 = this.f23369g;
            AbstractC5444k.m9028h(connectivityManager, "<this>");
            AbstractC5444k.m9028h(c3073v0, "networkCallback");
            connectivityManager.unregisterNetworkCallback(c3073v0);
        } catch (IllegalArgumentException e3) {
            C4521v.m7575e().m7580d(AbstractC5917j.f23370a, "Received exception while unregistering network callback", e3);
        } catch (SecurityException e8) {
            C4521v.m7575e().m7580d(AbstractC5917j.f23370a, "Received exception while unregistering network callback", e8);
        }
    }
}
