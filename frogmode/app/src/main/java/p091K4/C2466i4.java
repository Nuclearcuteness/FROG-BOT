package p091K4;

import android.content.SharedPreferences;
import android.support.v4.media.session.C6062z;
import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p007A7.C0179c;
import p008B.AbstractC0203L;
import p039E4.C0863y;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1149r;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12486g;
import p449z7.C12504y;
import p449z7.InterfaceC12497r;

/* renamed from: K4.i4 */
/* loaded from: classes.dex */
public final class C2466i4 implements InterfaceC12497r {

    /* renamed from: d */
    public static volatile File f8930d;

    /* renamed from: e */
    public static volatile C0179c f8931e;

    /* renamed from: f */
    public static volatile boolean f8932f;

    /* renamed from: h */
    public static volatile SharedPreferences f8934h;

    /* renamed from: b */
    public static final C2466i4 f8928b = new C2466i4();

    /* renamed from: c */
    public static final Object f8929c = new Object();

    /* renamed from: g */
    public static volatile EnumC2302W4 f8933g = EnumC2302W4.f8338t;

    /* renamed from: i */
    public static final C0916o f8935i = AbstractC12295c.m19507B(new C0863y(16));

    /* renamed from: j */
    public static final C0916o f8936j = AbstractC12295c.m19507B(new C0863y(17));

    /* renamed from: b */
    public static C0179c m4680b(EnumC2302W4 enumC2302W4, String str, String str2) {
        C12486g c12486g;
        Object m7903z;
        C6062z c6062z = new C6062z(2, false);
        C0916o c0916o = AbstractC2554o8.f9208a;
        C12469C m4783b = AbstractC2554o8.m4783b(new C12469C());
        File file = f8930d;
        if (file != null) {
            if (str2 != null) {
                file = new File(file.getParentFile(), str2);
            }
            try {
                m7903z = new C12486g(file, 2097152L);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c12486g = (C12486g) m7903z;
        } else {
            c12486g = null;
        }
        m4783b.f52525k = c12486g;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m4783b.m19706b(5L, timeUnit);
        m4783b.m19708d(5L, timeUnit);
        m4783b.m19705a(10L, timeUnit);
        c6062z.m10110y(new C12470D(m4783b));
        AbstractC5444k.m9028h(str, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str);
        c6062z.m10097g0(c12504y.m19777d());
        List list = enumC2302W4.f8347q;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(InetAddress.getByName((String) it.next()));
        }
        c6062z.m10105s(arrayList);
        return c6062z.m10106t();
    }

    /* renamed from: c */
    public static void m4681c(String str, Exception exc) {
        if (f8932f) {
            return;
        }
        f8932f = true;
        C3057n0 c3057n0 = C3057n0.f11008a;
        String str2 = f8933g.f8343m;
        String message = exc.getMessage();
        StringBuilder m519t = AbstractC0203L.m519t("AppDns ", str2, " unreachable at ", str, " (");
        m519t.append(message);
        m519t.append("); falling back to the system resolver");
        c3057n0.m5415e(m519t.toString());
    }

    /* renamed from: d */
    public static void m4682d() {
        f8932f = false;
        C3057n0.f11008a.m5415e("AppDns " + f8933g.f8343m + " answering again");
    }

    /* renamed from: e */
    public static void m4683e(EnumC2302W4 enumC2302W4) {
        AbstractC5444k.m9028h(enumC2302W4, "value");
        if (enumC2302W4 == f8933g) {
            return;
        }
        synchronized (f8929c) {
            if (enumC2302W4 == f8933g) {
                return;
            }
            C0179c c0179c = f8931e;
            String str = enumC2302W4.f8346p;
            f8931e = str != null ? m4680b(enumC2302W4, str, null) : null;
            f8933g = enumC2302W4;
            f8932f = false;
            C3057n0.f11008a.m5415e("AppDns resolver=".concat(enumC2302W4.f8343m));
            if (c0179c != null) {
                try {
                    C12486g c12486g = c0179c.m459c().f52567w;
                    if (c12486g != null) {
                        c12486g.close();
                    }
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
                try {
                    c0179c.m459c().f52558n.m19564a();
                } catch (Throwable th2) {
                    AbstractC4759u.m7903z(th2);
                }
            }
        }
    }

    @Override // p449z7.InterfaceC12497r
    /* renamed from: a */
    public final List mo426a(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        if (f8933g == EnumC2302W4.f8337s) {
            return ((C2494k4) f8936j.getValue()).mo426a(str);
        }
        C0179c c0179c = f8931e;
        if (c0179c == null) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                AbstractC5444k.m9027g(allByName, "getAllByName(hostname)");
                return AbstractC1145n.m2288v0(allByName);
            } catch (NullPointerException e3) {
                UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                unknownHostException.initCause(e3);
                throw unknownHostException;
            }
        }
        try {
            List mo426a = c0179c.mo426a(str);
            if (f8932f) {
                m4682d();
            }
            return mo426a;
        } catch (UnknownHostException e8) {
            String message = e8.getMessage();
            if (message != null && AbstractC7056w.m12383A0(message, ": NXDOMAIN", false)) {
                throw e8;
            }
            m4681c(str, e8);
            try {
                InetAddress[] allByName2 = InetAddress.getAllByName(str);
                AbstractC5444k.m9027g(allByName2, "getAllByName(hostname)");
                return AbstractC1145n.m2288v0(allByName2);
            } catch (NullPointerException e9) {
                UnknownHostException unknownHostException2 = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                unknownHostException2.initCause(e9);
                throw unknownHostException2;
            }
        } catch (Exception e10) {
            m4681c(str, e10);
            try {
                InetAddress[] allByName3 = InetAddress.getAllByName(str);
                AbstractC5444k.m9027g(allByName3, "getAllByName(hostname)");
                return AbstractC1145n.m2288v0(allByName3);
            } catch (NullPointerException e11) {
                UnknownHostException unknownHostException3 = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                unknownHostException3.initCause(e11);
                throw unknownHostException3;
            }
        }
    }
}
