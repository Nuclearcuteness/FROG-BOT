package p436y3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p011B2.C0320d;
import p220Z5.HandlerC5847e;
import p396t3.C11053Y0;
import p419w3.C11728C;

/* renamed from: y3.O */
/* loaded from: classes3.dex */
public final class ServiceConnectionC12080O extends AbstractC12103o implements ServiceConnection {

    /* renamed from: C */
    public static final /* synthetic */ int f50967C = 0;

    /* renamed from: A */
    public boolean f50968A;

    /* renamed from: B */
    public C11053Y0 f50969B;

    /* renamed from: u */
    public final ComponentName f50970u;

    /* renamed from: v */
    public final HandlerC5847e f50971v;

    /* renamed from: w */
    public final ArrayList f50972w;

    /* renamed from: x */
    public boolean f50973x;

    /* renamed from: y */
    public boolean f50974y;

    /* renamed from: z */
    public C12075J f50975z;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public ServiceConnectionC12080O(Context context, ComponentName componentName) {
        super(context, new C11728C(3, componentName));
        this.f50972w = new ArrayList();
        this.f50970u = componentName;
        this.f50971v = new HandlerC5847e();
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: c */
    public final AbstractC12101m mo19276c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
        }
        C0320d c0320d = this.f51057s;
        if (c0320d == null) {
            return null;
        }
        List list = (List) c0320d.f1023o;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12097i) list.get(i8)).m19322d().equals(str)) {
                C12078M c12078m = new C12078M(this, str);
                this.f50972w.add(c12078m);
                if (this.f50968A) {
                    c12078m.mo19262c(this.f50975z);
                }
                m19284m();
                return c12078m;
            }
        }
        return null;
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: d */
    public final AbstractC12102n mo19277d(String str) {
        if (str != null) {
            return m19281j(str, null);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: e */
    public final AbstractC12102n mo19278e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return m19281j(str, str2);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    @Override // p436y3.AbstractC12103o
    /* renamed from: f */
    public final void mo19279f(C12098j c12098j) {
        if (this.f50968A) {
            C12075J c12075j = this.f50975z;
            int i8 = c12075j.f50943d;
            c12075j.f50943d = i8 + 1;
            c12075j.m19257b(10, i8, 0, c12098j != null ? c12098j.f51034a : null, null);
        }
        m19284m();
    }

    /* renamed from: i */
    public final void m19280i() {
        if (this.f50974y) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.f50970u);
        try {
            this.f50974y = this.f51051m.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    /* renamed from: j */
    public final C12079N m19281j(String str, String str2) {
        C0320d c0320d = this.f51057s;
        if (c0320d == null) {
            return null;
        }
        List list = (List) c0320d.f1023o;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C12097i) list.get(i8)).m19322d().equals(str)) {
                C12079N c12079n = new C12079N(this, str, str2);
                this.f50972w.add(c12079n);
                if (this.f50968A) {
                    c12079n.mo19262c(this.f50975z);
                }
                m19284m();
                return c12079n;
            }
        }
        return null;
    }

    /* renamed from: k */
    public final void m19282k() {
        if (this.f50975z != null) {
            m19327g(null);
            this.f50968A = false;
            ArrayList arrayList = this.f50972w;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((InterfaceC12076K) arrayList.get(i8)).mo19261b();
            }
            C12075J c12075j = this.f50975z;
            c12075j.m19257b(2, 0, 0, null, null);
            c12075j.f50941b.f37035b.clear();
            c12075j.f50940a.getBinder().unlinkToDeath(c12075j, 0);
            ServiceConnectionC12080O serviceConnectionC12080O = c12075j.f50948i;
            serviceConnectionC12080O.f50971v.post(new RunnableC12074I(c12075j, 0));
            this.f50975z = null;
        }
    }

    /* renamed from: l */
    public final void m19283l() {
        if (this.f50974y) {
            this.f50974y = false;
            m19282k();
            try {
                this.f51051m.unbindService(this);
            } catch (IllegalArgumentException e3) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e3);
            }
        }
    }

    /* renamed from: m */
    public final void m19284m() {
        if (!this.f50973x || (this.f51055q == null && this.f50972w.isEmpty())) {
            m19283l();
        } else {
            m19280i();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f50974y) {
            m19282k();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        C12075J c12075j = new C12075J(this, messenger);
                        int i8 = c12075j.f50943d;
                        c12075j.f50943d = i8 + 1;
                        c12075j.f50946g = i8;
                        if (c12075j.m19257b(1, i8, 4, null, null)) {
                            try {
                                c12075j.f50940a.getBinder().linkToDeath(c12075j, 0);
                                this.f50975z = c12075j;
                                return;
                            } catch (RemoteException unused) {
                                c12075j.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        m19282k();
    }

    public final String toString() {
        return "Service connection " + this.f50970u.flattenToShortString();
    }
}
