package p193W4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p041E6.C0913l;
import p136P7.C3588j;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7056w;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: W4.H0 */
/* loaded from: classes3.dex */
public final class C5269H0 {

    /* renamed from: a */
    public static final C10725c f21286a = new C10725c();

    /* renamed from: b */
    public static final C11862s f21287b = AbstractC10102f.m16041H(new C5325a0(11));

    /* renamed from: c */
    public static final C12470D f21288c;

    /* renamed from: d */
    public static volatile C5319Y0 f21289d;

    static {
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(6L, timeUnit);
        c12469c.m19708d(8L, timeUnit);
        c12469c.m19705a(10L, timeUnit);
        f21288c = new C12470D(c12469c);
    }

    /* renamed from: a */
    public static final String m8784a(long j8, String str) {
        InterfaceC3590l mo2384l;
        if (!AbstractC7056w.m12391I0(str, "https://www.viz.com/", false)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "FrogAnime/0.10 (publisher schedule)");
        C12476J m2010f = f21288c.m19710b(c12472f.m19712b()).m2010f();
        int i8 = m2010f.f52603p;
        try {
            if (i8 == 429) {
                throw new C5383o2(AbstractC5275J0.m8805e(System.currentTimeMillis(), C12476J.m19737c("Retry-After", m2010f)));
            }
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("Publisher returned HTTP " + i8).toString());
            }
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            if (abstractC12477K == null || (mo2384l = abstractC12477K.mo2384l()) == null) {
                throw new IllegalStateException("Publisher sent an empty response");
            }
            mo2384l.mo6574j(j8);
            C3588j mo6580r = mo2384l.mo6580r();
            long min = Math.min(mo2384l.mo6580r().f12991n, j8);
            mo6580r.getClass();
            String m6649R = mo6580r.m6649R(min, AbstractC7034a.f28352a);
            m2010f.close();
            return m6649R;
        } finally {
        }
    }

    /* renamed from: c */
    public static C5319Y0 m8786c(Context context) {
        Object m7903z;
        String string;
        Object m7903z2;
        AbstractC5444k.m9028h(context, "context");
        C5319Y0 c5319y0 = f21289d;
        if (c5319y0 != null) {
            return c5319y0;
        }
        try {
            string = context.getSharedPreferences("frog_manga_schedule", 0).getString("snapshot", null);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (string == null) {
            return new C5319Y0();
        }
        if (string.length() > 500000) {
            return new C5319Y0();
        }
        C11862s c11862s = f21287b;
        c11862s.getClass();
        C5319Y0 c5319y02 = (C5319Y0) c11862s.m19038b(string, C5319Y0.Companion.serializer());
        List list = c5319y02.f21523b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C5318Y c5318y = (C5318Y) obj;
            try {
                m7903z2 = c5318y.m8810b();
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (!(m7903z2 instanceof C0913l) && AbstractC7056w.m12391I0(c5318y.f21513c, "https://www.viz.com/", false)) {
                arrayList.add(obj);
            }
        }
        m7903z = C5319Y0.m8813a(c5319y02, arrayList, 0L, 253);
        Object c5319y03 = new C5319Y0();
        if (m7903z instanceof C0913l) {
            m7903z = c5319y03;
        }
        C5319Y0 c5319y04 = (C5319Y0) m7903z;
        f21289d = c5319y04;
        return c5319y04;
    }
}
