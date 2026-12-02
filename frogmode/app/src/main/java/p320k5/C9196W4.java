package p320k5;

import android.content.Context;
import android.os.SystemClock;
import android.util.LruCache;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7625A;
import p293h7.C7640H0;
import p293h7.C7703r;
import p293h7.InterfaceC7692l0;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p357o7.C10363e;
import p375q7.C10725c;

/* renamed from: k5.W4 */
/* loaded from: classes3.dex */
public final class C9196W4 {

    /* renamed from: a */
    public final EnumC9062H4 f38754a;

    /* renamed from: b */
    public final C10207e f38755b;

    /* renamed from: c */
    public final Context f38756c;

    /* renamed from: d */
    public final C9285f7 f38757d;

    /* renamed from: e */
    public final LruCache f38758e;

    /* renamed from: f */
    public final LruCache f38759f;

    /* renamed from: g */
    public final C10725c f38760g;

    /* renamed from: h */
    public C9107M4 f38761h;

    public C9196W4(Context context, EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        this.f38754a = enumC9062H4;
        C7640H0 m13223d = AbstractC7635F.m13223d();
        C10363e c10363e = AbstractC7655P.f31475a;
        this.f38755b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a.f36049r));
        this.f38756c = context.getApplicationContext();
        this.f38757d = C9285f7.f39141n.m15102b(context);
        this.f38758e = new LruCache(12);
        this.f38759f = new LruCache(32);
        this.f38760g = new C10725c();
    }

    /* renamed from: b */
    public static C9261d3 m15357b(C9196W4 c9196w4, C9080J4 c9080j4, Long l8, boolean z8, Map map, int i8) {
        Long l9 = (i8 & 2) != 0 ? null : l8;
        boolean z9 = (i8 & 4) != 0 ? false : z8;
        Map map2 = (i8 & 8) != 0 ? C1119A.f3913m : map;
        C10207e c10207e = c9196w4.f38755b;
        C7640H0 c7640h0 = l9 != null ? new C7640H0((InterfaceC7692l0) c10207e.f43580m.mo3363z(C7625A.f31439n)) : null;
        C10207e m13221b = c7640h0 != null ? AbstractC7635F.m13221b(c10207e.f43580m.mo3362t(c7640h0)) : null;
        C9144Q5 m15359c = c9196w4.m15359c(c9080j4);
        C7703r m13220a = AbstractC7635F.m13220a();
        if (l9 == null) {
            m13220a.m13344c0(C0900B.f3255a);
        }
        List list = c9080j4.f38084c;
        C9528m0 m15748b = AbstractC9502Z.m15748b(new C9089K4(2, SystemClock.elapsedRealtime(), AbstractC1148q.m2347j0(m15359c), !list.isEmpty()));
        return new C9261d3(m15748b, AbstractC7635F.m13243x(c10207e, null, null, new C9187V4(m15359c, l9, m13221b, c9080j4, c9196w4, list, m15748b, c7640h0, m13220a, z9, map2, null), 3), c7640h0, m13220a);
    }

    /* renamed from: a */
    public final C9261d3 m15358a(C9080J4 c9080j4) {
        C9107M4 c9107m4 = this.f38761h;
        if (c9107m4 != null) {
            if (!AbstractC5444k.m9023c(c9107m4.f38227a, c9080j4) || SystemClock.elapsedRealtime() - c9107m4.f38229c >= 20000) {
                c9107m4 = null;
            }
            if (c9107m4 != null) {
                return c9107m4.f38228b;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final C9144Q5 m15359c(C9080J4 c9080j4) {
        C9144Q5 m15280d;
        C9098L4 c9098l4 = (C9098L4) this.f38758e.get(c9080j4);
        if (c9098l4 != null) {
            if (SystemClock.elapsedRealtime() - c9098l4.f38182b >= 60000) {
                c9098l4 = null;
            }
            if (c9098l4 != null) {
                m15280d = c9098l4.f38181a.m15280d(System.currentTimeMillis() / 1000);
                return m15280d;
            }
        }
        return null;
    }
}
