package p109M4;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import p041E6.C0911j;
import p050F6.AbstractC1125G;

/* renamed from: M4.y0 */
/* loaded from: classes.dex */
public abstract class AbstractC3079y0 {

    /* renamed from: a */
    public static final Object f11085a = new Object();

    /* renamed from: b */
    public static final LinkedHashMap f11086b = new LinkedHashMap();

    /* renamed from: a */
    public static void m5454a(int i8, String str) {
        Map m2226e0;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (f11085a) {
            try {
                LinkedHashMap linkedHashMap = f11086b;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new C3077x0();
                    linkedHashMap.put(str, obj);
                }
                C3077x0 c3077x0 = (C3077x0) obj;
                int m5434a = c3077x0.m5434a();
                if (i8 < 0) {
                    i8 = 0;
                }
                c3077x0.m5441h(i8);
                if (c3077x0.m5434a() > m5434a) {
                    c3077x0.m5447n(c3077x0.m5440g() + 1);
                }
                if (m5434a == 0 && c3077x0.m5434a() > 0) {
                    c3077x0.m5442i(elapsedRealtime);
                } else if (m5434a > 0 && c3077x0.m5434a() == 0) {
                    long m5435b = elapsedRealtime - c3077x0.m5435b();
                    if (m5435b < 0) {
                        m5435b = 0;
                    }
                    c3077x0.m5444k(m5435b);
                    c3077x0.m5445l(Math.max(c3077x0.m5438e(), m5435b));
                    c3077x0.m5442i(0L);
                }
                m2226e0 = AbstractC1125G.m2226e0(new C0911j("resolver", str), new C0911j("activeRequests", Integer.valueOf(c3077x0.m5434a())), new C0911j("attachedViews", Integer.valueOf(c3077x0.m5436c())), new C0911j("requestCount", Long.valueOf(c3077x0.m5440g())));
            } catch (Throwable th) {
                throw th;
            }
        }
        C3057n0.m5402f(C3057n0.f11008a, "resolver", "demand.changed", m2226e0, 8);
    }

    /* renamed from: b */
    public static void m5455b(String str, Boolean bool) {
        long m5439f;
        synchronized (f11085a) {
            try {
                LinkedHashMap linkedHashMap = f11086b;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new C3077x0();
                    linkedHashMap.put(str, obj);
                }
                C3077x0 c3077x0 = (C3077x0) obj;
                c3077x0.m5446m(c3077x0.m5439f() + 1);
                m5439f = c3077x0.m5439f();
            } catch (Throwable th) {
                throw th;
            }
        }
        C3057n0.m5402f(C3057n0.f11008a, "resolver", "renderer.gone", AbstractC1125G.m2226e0(new C0911j("resolver", str), new C0911j("crashed", bool), new C0911j("count", Long.valueOf(m5439f))), 8);
    }

    /* renamed from: c */
    public static void m5456c(String str, boolean z8) {
        Map m2226e0;
        synchronized (f11085a) {
            try {
                LinkedHashMap linkedHashMap = f11086b;
                Object obj = linkedHashMap.get(str);
                Object obj2 = obj;
                if (obj == null) {
                    C3077x0 c3077x0 = new C3077x0();
                    linkedHashMap.put(str, c3077x0);
                    obj2 = c3077x0;
                }
                C3077x0 c3077x02 = (C3077x0) obj2;
                c3077x02.m5443j(z8 ? 1 : 0);
                m2226e0 = AbstractC1125G.m2226e0(new C0911j("resolver", str), new C0911j("attached", Boolean.valueOf(z8)), new C0911j("activeRequests", Integer.valueOf(c3077x02.m5434a())));
            } catch (Throwable th) {
                throw th;
            }
        }
        C3057n0.m5402f(C3057n0.f11008a, "resolver", "webview.".concat(z8 ? "attached" : "detached"), m2226e0, 8);
    }
}
