package p193W4;

import android.content.Context;
import android.support.v4.media.session.C6062z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p041E6.C0913l;
import p042E7.C0937j;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p068H7.C1497g;
import p091K4.C2465i3;
import p102L6.EnumC2975a;
import p150R4.C3906j3;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p304j$.time.LocalDate;
import p329l5.C9602B4;
import p333m0.AbstractC10102f;
import p414v7.C11588d;
import p423w7.C11862s;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: W4.C */
/* loaded from: classes3.dex */
public final class C5253C {

    /* renamed from: a */
    public static final C5253C f21161a = new C5253C();

    /* renamed from: b */
    public static final C11862s f21162b = AbstractC10102f.m16041H(new C3906j3(26));

    /* renamed from: c */
    public static final C12470D f21163c;

    /* renamed from: d */
    public static final LinkedHashMap f21164d;

    /* renamed from: e */
    public static boolean f21165e;

    static {
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(6L, timeUnit);
        c12469c.m19708d(8L, timeUnit);
        c12469c.m19705a(12L, timeUnit);
        f21163c = new C12470D(c12469c);
        f21164d = new LinkedHashMap();
    }

    /* renamed from: a */
    public static final Object m8742a(Context context, String str, C1497g c1497g, C5420z c5420z) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c5420z));
        c7691l.m13310u();
        C12472F m3225k = c1497g.m3225k();
        m3225k.m19715e("User-Agent", "FrogAnime/0.10 (community chapter calendar)");
        C0937j m19710b = f21163c.m19710b(m3225k.m19712b());
        c7691l.m13312w(new C2465i3(m19710b, 4));
        m19710b.m2009e(new C6062z(c7691l, context, str, 16));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* renamed from: d */
    public static Object m8743d(Context context, LocalDate localDate, C9602B4 c9602b4) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5250B(context, localDate, false, null), c9602b4);
    }

    /* renamed from: b */
    public final synchronized C5376n m8744b(Context context, LocalDate localDate) {
        C5376n c5376n;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(localDate, "date");
        m8745c(context);
        c5376n = (C5376n) f21164d.get(localDate.toString());
        if (c5376n == null) {
            String localDate2 = localDate.toString();
            AbstractC5444k.m9027g(localDate2, "toString(...)");
            c5376n = new C5376n(0, 0L, localDate2, C1157z.f3959m);
        }
        return c5376n;
    }

    /* renamed from: c */
    public final synchronized void m8745c(Context context) {
        Object m7903z;
        Object m7903z2;
        Object m7903z3;
        try {
            if (f21165e) {
                return;
            }
            f21165e = true;
            Object obj = null;
            String string = context.getSharedPreferences("frog_manga_community_schedule", 0).getString("days", null);
            if (string == null) {
                return;
            }
            if (string.length() > 900000) {
                return;
            }
            try {
                C11862s c11862s = f21162b;
                c11862s.getClass();
                m7903z = (List) c11862s.m19038b(string, new C11588d(C5376n.Companion.serializer(), 0));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                obj = m7903z;
            }
            List list = (List) obj;
            if (list != null) {
                for (C5376n c5376n : AbstractC1147p.m2327m1(10, list)) {
                    try {
                        m7903z2 = LocalDate.parse(c5376n.f21821a);
                    } catch (Throwable th2) {
                        m7903z2 = AbstractC4759u.m7903z(th2);
                    }
                    if (!(m7903z2 instanceof C0913l)) {
                        LinkedHashMap linkedHashMap = f21164d;
                        String str = c5376n.f21821a;
                        List list2 = c5376n.f21823c;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            C5318Y c5318y = (C5318Y) obj2;
                            try {
                                m7903z3 = c5318y.m8810b();
                            } catch (Throwable th3) {
                                m7903z3 = AbstractC4759u.m7903z(th3);
                            }
                            if (!(m7903z3 instanceof C0913l)) {
                                if (!AbstractC7056w.m12391I0(c5318y.f21513c, "https://mangadex.org/chapter/", false) && !AbstractC7056w.m12391I0(c5318y.f21513c, "https://www.mangaupdates.com/series/", false)) {
                                }
                                arrayList.add(obj2);
                            }
                        }
                        String str2 = c5376n.f21821a;
                        long j8 = c5376n.f21822b;
                        int i8 = c5376n.f21824d;
                        AbstractC5444k.m9028h(str2, "date");
                        linkedHashMap.put(str, new C5376n(i8, j8, str2, arrayList));
                    }
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
