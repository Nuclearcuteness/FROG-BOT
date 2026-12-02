package p057G4;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.C1157z;
import p102L6.EnumC2975a;
import p122O1.C3236a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p316k1.AbstractC8970b;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p375q7.C10725c;

/* renamed from: G4.F */
/* loaded from: classes3.dex */
public final class C1248F {

    /* renamed from: a */
    public final C3236a f4316a;

    /* renamed from: b */
    public final NsdManager f4317b;

    /* renamed from: c */
    public final WifiManager f4318c;

    /* renamed from: d */
    public final C9528m0 f4319d;

    /* renamed from: e */
    public final C9497U f4320e;

    /* renamed from: f */
    public final C10725c f4321f;

    /* renamed from: g */
    public C1247E f4322g;

    /* renamed from: h */
    public WifiManager.MulticastLock f4323h;

    public C1248F(Context context, C3236a c3236a) {
        AbstractC5444k.m9028h(context, "context");
        this.f4316a = c3236a;
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("servicediscovery");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
        this.f4317b = (NsdManager) systemService;
        this.f4318c = (WifiManager) AbstractC8970b.m15001A(applicationContext, WifiManager.class);
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        this.f4319d = m15748b;
        this.f4320e = new C9497U(m15748b);
        this.f4321f = new C10725c();
    }

    /* renamed from: a */
    public static final Object m2659a(C1248F c1248f, NsdServiceInfo nsdServiceInfo, String str, C1246D c1246d) {
        Object m7903z;
        c1248f.getClass();
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c1246d));
        c7691l.m13310u();
        try {
            c1248f.f4317b.resolveService(nsdServiceInfo, new C1244B(str, c7691l));
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C9528m0 c9528m0 = AbstractC1258P.f4355a;
            AbstractC1258P.m2672a("resolveService threw for \"" + str + "\": " + m1988a.getClass().getSimpleName());
            if (c7691l.m13314z()) {
                c7691l.mo623k(null);
            }
        }
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* renamed from: b */
    public final void m2660b() {
        C1247E c1247e = this.f4322g;
        if (c1247e != null) {
            this.f4322g = null;
            try {
                this.f4317b.stopServiceDiscovery(c1247e);
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        WifiManager.MulticastLock multicastLock = this.f4323h;
        if (multicastLock != null) {
            try {
                if (multicastLock.isHeld()) {
                    multicastLock.release();
                }
            } catch (Throwable th2) {
                AbstractC4759u.m7903z(th2);
            }
        }
        this.f4323h = null;
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f4319d;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
    }
}
