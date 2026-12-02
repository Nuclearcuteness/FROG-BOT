package p091K4;

import java.util.LinkedHashMap;
import p039E4.C0863y;
import p041E6.C0916o;
import p070I0.C1633q;
import p109M4.C3057n0;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.i9 */
/* loaded from: classes.dex */
public final class C2471i9 {

    /* renamed from: c */
    public static long f8942c;

    /* renamed from: d */
    public static boolean f8943d;

    /* renamed from: a */
    public static final C6491A f8940a = new C6491A(new C1633q(0, new C2471i9(), C2471i9.class, "nowMs", "nowMs()J", 0, 4));

    /* renamed from: b */
    public static final Object f8941b = new Object();

    /* renamed from: e */
    public static final C0916o f8944e = AbstractC12295c.m19507B(new C0863y(23));

    /* renamed from: a */
    public static void m4684a(Throwable th) {
        synchronized (f8941b) {
            f8943d = false;
        }
        if (th != null) {
            C3057n0.f11008a.m5419t("MegaPlay health refresh failed (retaining unexpired rules)", th);
        }
    }

    /* renamed from: b */
    public static void m4685b() {
        synchronized (f8941b) {
            long nanoTime = System.nanoTime() / 1000000;
            if (!f8943d && nanoTime >= f8942c) {
                f8943d = true;
                f8942c = nanoTime + 30000;
                try {
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i("https://megaplay.buzz/lib/check_domain.json?cache_burst=" + System.currentTimeMillis());
                    c12472f.m19715e("Accept", "application/json");
                    c12472f.m19715e("Cache-Control", "no-cache");
                    ((C12470D) f8944e.getValue()).m19710b(c12472f.m19712b()).m2009e(new C2203P());
                } catch (Exception e3) {
                    m4684a(e3);
                }
            }
        }
    }

    /* renamed from: c */
    public static String m4686c(String str, String str2) {
        C12505z c12505z;
        C12505z c12505z2;
        if (str2 != null) {
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, str);
                c12505z = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z = null;
            }
            if (c12505z != null) {
                C7047n c7047n = AbstractC2499k9.f9028a;
                if (c12505z.f52741j && c12505z.f52736e == 443) {
                    try {
                        C12504y c12504y2 = new C12504y();
                        c12504y2.m19782i(null, str2);
                        c12505z2 = c12504y2.m19777d();
                    } catch (IllegalArgumentException unused2) {
                        c12505z2 = null;
                    }
                    if (AbstractC5444k.m9023c(c12505z2 != null ? c12505z2.f52735d : null, "megaplay.buzz")) {
                        if (AbstractC2499k9.f9028a.m12322a(c12505z.m19787b())) {
                            m4685b();
                            C6491A c6491a = f8940a;
                            synchronized (c6491a) {
                                try {
                                    String str3 = (String) c6491a.f26216p;
                                    if (str3 != null) {
                                        Long l8 = (Long) ((LinkedHashMap) c6491a.f26215o).get(c12505z.f52735d);
                                        if ((l8 != null ? l8.longValue() : 0L) > ((Number) ((C1633q) c6491a.f26214n).mo15a()).longValue()) {
                                            if (!AbstractC5444k.m9023c(c12505z.f52735d, str3) && !AbstractC7056w.m12383A0(c12505z.f52735d, ".".concat(str3), false)) {
                                                C12504y m19791f = c12505z.m19791f();
                                                m19791f.m19781h(str3);
                                                c12505z = m19791f.m19777d();
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                            return c12505z.f52740i;
                        }
                    }
                }
            }
        }
        return str;
    }
}
