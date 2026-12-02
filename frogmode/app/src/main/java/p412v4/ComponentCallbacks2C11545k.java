package p412v4;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;
import p247c4.C6491A;
import p281g4.C7494k;
import p316k1.AbstractC8970b;
import p358p.C10463l;
import p363p4.C10617e;
import p372q4.InterfaceC10703e;

/* renamed from: v4.k */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C11545k implements ComponentCallbacks2 {

    /* renamed from: m */
    public final WeakReference f49140m;

    /* renamed from: n */
    public Context f49141n;

    /* renamed from: o */
    public InterfaceC10703e f49142o;

    /* renamed from: p */
    public boolean f49143p;

    /* renamed from: q */
    public boolean f49144q = true;

    public ComponentCallbacks2C11545k(C7494k c7494k) {
        this.f49140m = new WeakReference(c7494k);
    }

    /* renamed from: a */
    public final synchronized void m18820a() {
        InterfaceC10703e c10463l;
        try {
            C7494k c7494k = (C7494k) this.f49140m.get();
            if (c7494k == null) {
                m18821b();
            } else if (this.f49142o == null) {
                if (c7494k.f30912e.f49133b) {
                    Context context = c7494k.f30908a;
                    ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC8970b.m15001A(context, ConnectivityManager.class);
                    if (connectivityManager == null || AbstractC8970b.m15025j(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        c10463l = new C10463l(3);
                    } else {
                        try {
                            c10463l = new C6491A(connectivityManager, this);
                        } catch (Exception unused) {
                            c10463l = new C10463l(3);
                        }
                    }
                } else {
                    c10463l = new C10463l(3);
                }
                this.f49142o = c10463l;
                this.f49144q = c10463l.mo11299m();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final synchronized void m18821b() {
        try {
            if (this.f49143p) {
                return;
            }
            this.f49143p = true;
            Context context = this.f49141n;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            InterfaceC10703e interfaceC10703e = this.f49142o;
            if (interfaceC10703e != null) {
                interfaceC10703e.shutdown();
            }
            this.f49140m.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        if (((C7494k) this.f49140m.get()) == null) {
            m18821b();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i8) {
        C7494k c7494k = (C7494k) this.f49140m.get();
        if (c7494k != null) {
            C10617e c10617e = (C10617e) c7494k.f30910c.getValue();
            if (c10617e != null) {
                c10617e.f45290a.mo11335f(i8);
                c10617e.f45291b.mo2036f(i8);
            }
        } else {
            m18821b();
        }
    }
}
