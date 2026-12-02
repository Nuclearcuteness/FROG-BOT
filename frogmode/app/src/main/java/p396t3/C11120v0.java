package p396t3;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
import p003A2.C0070g0;
import p129P.AbstractC3489c;
import p172U1.InterfaceC4684e0;
import p199X1.InterfaceC5621d;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p403u3.C11266L;
import p403u3.C11271Q;

/* renamed from: t3.v0 */
/* loaded from: classes3.dex */
public class C11120v0 {

    /* renamed from: b */
    public static final Object f47326b = new Object();

    /* renamed from: c */
    public static final HashMap f47327c = new HashMap();

    /* renamed from: a */
    public final C11008B0 f47328a;

    public C11120v0(AbstractServiceC11034O0 abstractServiceC11034O0, String str, InterfaceC4684e0 interfaceC4684e0, PendingIntent pendingIntent, C8354n0 c8354n0, C8354n0 c8354n02, C8354n0 c8354n03, InterfaceC11105q0 interfaceC11105q0, Bundle bundle, Bundle bundle2, InterfaceC5621d interfaceC5621d, boolean z8, boolean z9) {
        synchronized (f47326b) {
            HashMap hashMap = f47327c;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            hashMap.put(str, this);
        }
        this.f47328a = new C11008B0(this, abstractServiceC11034O0, str, interfaceC4684e0, pendingIntent, c8354n0, c8354n02, c8354n03, interfaceC11105q0, bundle, bundle2, interfaceC5621d, z8, z9);
    }

    /* renamed from: e */
    public static C11120v0 m18373e(Uri uri) {
        synchronized (f47326b) {
            try {
                for (C11120v0 c11120v0 : f47327c.values()) {
                    if (Objects.equals(c11120v0.f47328a.f46789b, uri)) {
                        return c11120v0;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final String m18374a() {
        return this.f47328a.f46796i;
    }

    /* renamed from: b */
    public final C11008B0 m18375b() {
        return this.f47328a;
    }

    /* renamed from: c */
    public final IBinder m18376c() {
        ServiceC11036P0 serviceC11036P0;
        C11008B0 c11008b0 = this.f47328a;
        synchronized (c11008b0.f46788a) {
            try {
                if (c11008b0.f46811x == null) {
                    C11271Q c11271q = ((C11266L) c11008b0.f46795h.f46877l.f47926n).f47906c;
                    ServiceC11036P0 serviceC11036P02 = new ServiceC11036P0(c11008b0);
                    serviceC11036P02.m18039a(c11271q);
                    c11008b0.f46811x = serviceC11036P02;
                }
                serviceC11036P0 = c11008b0.f46811x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return serviceC11036P0.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    /* renamed from: d */
    public final InterfaceC4684e0 m18377d() {
        return (InterfaceC4684e0) this.f47328a.f46807t.f11719n;
    }

    /* renamed from: f */
    public final boolean m18378f() {
        return this.f47328a.m18003k();
    }

    /* renamed from: g */
    public final void m18379g() {
        try {
            synchronized (f47326b) {
                f47327c.remove(this.f47328a.f46796i);
            }
            this.f47328a.m18011t();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    public final void m18380h(List list) {
        AbstractC8318Q m13922p = AbstractC8318Q.m13922p(list);
        C11008B0 c11008b0 = this.f47328a;
        c11008b0.f46786C = m13922p;
        c11008b0.f46795h.m18026Z(m13922p);
        c11008b0.m17996d(new C0070g0(28, m13922p));
    }

    /* renamed from: i */
    public final void m18381i(InterfaceC4684e0 interfaceC4684e0) {
        interfaceC4684e0.getClass();
        AbstractC3489c.m6489z(interfaceC4684e0.mo5686T0());
        AbstractC3489c.m6489z(interfaceC4684e0.mo5684S0() == m18377d().mo5684S0());
        AbstractC3489c.m6426F(interfaceC4684e0.mo5684S0() == Looper.myLooper());
        C11008B0 c11008b0 = this.f47328a;
        C11100o1 c11100o1 = c11008b0.f46807t;
        if (interfaceC4684e0 == ((InterfaceC4684e0) c11100o1.f11719n)) {
            return;
        }
        c11008b0.m18014w(c11100o1, new C11100o1(2, interfaceC4684e0));
    }
}
