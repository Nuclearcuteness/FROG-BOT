package p091K4;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.AbstractC3369d0;
import p129P.AbstractC3487a;
import p136P7.InterfaceC3590l;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p320k5.C9101L7;
import p320k5.C9192W0;
import p320k5.C9466z1;
import p329l5.C9894h5;
import p333m0.AbstractC10102f;
import p333m0.C10100d;
import p359p0.C10516Y;
import p399u.AbstractC11155I;
import p399u.C11147A;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11179d0;
import p399u.C11183f0;
import p399u.C11191n;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11328C0;
import p449z7.AbstractC12477K;
import p449z7.C12476J;

/* renamed from: K4.Sa */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2255Sa implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f8186m;

    /* renamed from: n */
    public final /* synthetic */ boolean f8187n;

    public /* synthetic */ C2255Sa(int i8, boolean z8) {
        this.f8186m = i8;
        this.f8187n = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean m2294F0;
        Long m12395M0;
        int i8 = 5;
        String str = null;
        switch (this.f8186m) {
            case 0:
                String str2 = (String) obj;
                if (this.f8187n) {
                    m2294F0 = AbstractC3369d0.m6022e(str2);
                } else {
                    Set m2244W = AbstractC1130L.m2244W("ja", "jpn");
                    if (str2 != null) {
                        String lowerCase = str2.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        str = AbstractC7049p.m12376y1('-', lowerCase, lowerCase);
                    }
                    m2294F0 = AbstractC1147p.m2294F0(m2244W, str);
                }
                return Boolean.valueOf(m2294F0);
            case 1:
                C12476J c12476j = (C12476J) obj;
                if (this.f8187n && c12476j.f52603p == 429) {
                    String m19737c = C12476J.m19737c("Retry-After", c12476j);
                    long m6303G = AbstractC3487a.m6303G((m19737c == null || (m12395M0 = AbstractC7056w.m12395M0(m19737c)) == null) ? 30L : m12395M0.longValue(), 1L, 3600L);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    C9466z1.f39975i = TimeUnit.SECONDS.toNanos(m6303G) + System.nanoTime();
                }
                if (!c12476j.m19739e()) {
                    throw new IllegalStateException("The catalogue is temporarily unavailable.");
                }
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                InterfaceC3590l mo2384l = abstractC12477K.mo2384l();
                if (mo2384l.mo6574j(4194305L)) {
                    throw new IllegalStateException("The catalogue response is too large.");
                }
                String mo6583v = mo2384l.mo6583v();
                String m19737c2 = C12476J.m19737c("X-WP-Total", c12476j);
                Integer m12394L0 = m19737c2 != null ? AbstractC7056w.m12394L0(m19737c2) : null;
                String m19737c3 = C12476J.m19737c("X-WP-TotalPages", c12476j);
                return new C9192W0(mo6583v, m12394L0, m19737c3 != null ? AbstractC7056w.m12394L0(m19737c3) : null);
            case 2:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16921a(this.f8187n ? 1.0f : 0.45f);
                return C0900B.f3255a;
            case 3:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                c10516y2.m16937u(-(c10516y2.mo615b() * (this.f8187n ? 42 : 5)));
                return C0900B.f3255a;
            case 4:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5640k(c3223k, this.f8187n ? "Expanded" : "Collapsed");
                return C0900B.f3255a;
            case 5:
                C10516Y c10516y3 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y3, "$this$graphicsLayer");
                if (this.f8187n) {
                    c10516y3.m16930l(1.03f);
                    c10516y3.m16931m(1.03f);
                }
                return C0900B.f3255a;
            case 6:
                C10516Y c10516y4 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y4, "$this$graphicsLayer");
                c10516y4.m16921a(this.f8187n ? 1.0f : 0.5f);
                return C0900B.f3255a;
            default:
                C11191n c11191n = (C11191n) obj;
                AbstractC5444k.m9028h(c11191n, "$this$AnimatedContent");
                boolean z8 = c11191n.mo18414c() != null && (c11191n.mo18412a() == null || (c11191n.mo18414c() instanceof C9101L7));
                if (this.f8187n) {
                    return AbstractC10102f.m16039F0(AbstractC11155I.m18401b(AbstractC11365d.m18587r(100, 0, null, 6), 2), AbstractC11155I.m18402c(AbstractC11365d.m18587r(100, 0, null, 6), 2));
                }
                if (!z8) {
                    return AbstractC10102f.m16039F0(AbstractC11155I.m18401b(AbstractC11365d.m18587r(200, 0, null, 6), 2), new C11161O(new C11183f0((C11162P) null, new C11179d0(new C10100d(new C9894h5(10), i8), AbstractC11365d.m18587r(240, 0, null, 6)), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18406a(AbstractC11155I.m18402c(AbstractC11365d.m18587r(160, 0, null, 6), 2)));
                }
                C11326B0 m18587r = AbstractC11365d.m18587r(260, 0, null, 6);
                C9894h5 c9894h5 = new C9894h5(9);
                C11328C0 c11328c0 = AbstractC11155I.f47475a;
                return AbstractC10102f.m16039F0(new C11160N(new C11183f0((C11162P) null, new C11179d0(new C10100d(c9894h5, 3), m18587r), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18405a(AbstractC11155I.m18401b(AbstractC11365d.m18587r(220, 0, null, 6), 2)), AbstractC11155I.m18402c(AbstractC11365d.m18587r(140, 0, null, 6), 2));
        }
    }
}
