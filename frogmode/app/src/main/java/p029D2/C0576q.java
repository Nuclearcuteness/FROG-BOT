package p029D2;

import p172U1.C4708q0;
import p271f3.AbstractC7166j;
import p301i6.AbstractC8304C;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8350l0;
import p301i6.C8348k0;
import p301i6.C8354n0;

/* renamed from: D2.q */
/* loaded from: classes3.dex */
public final class C0576q extends AbstractC0578s implements Comparable {

    /* renamed from: q */
    public final int f2052q;

    /* renamed from: r */
    public final boolean f2053r;

    /* renamed from: s */
    public final boolean f2054s;

    /* renamed from: t */
    public final boolean f2055t;

    /* renamed from: u */
    public final int f2056u;

    /* renamed from: v */
    public final int f2057v;

    /* renamed from: w */
    public final int f2058w;

    /* renamed from: x */
    public final int f2059x;

    /* renamed from: y */
    public final boolean f2060y;

    public C0576q(int i8, C4708q0 c4708q0, int i9, C0572m c0572m, int i10, String str, String str2) {
        super(i8, c4708q0, i9);
        int i11;
        int i12 = 0;
        this.f2053r = AbstractC7166j.m12516j(i10, false);
        int i13 = this.f2064p.f18555e & (~c0572m.f18686y);
        this.f2054s = (i13 & 1) != 0;
        this.f2055t = (i13 & 2) != 0;
        C8354n0 c8354n0 = c0572m.f18683v;
        C8354n0 m13924t = str2 != null ? AbstractC8318Q.m13924t(str2) : c8354n0.isEmpty() ? AbstractC8318Q.m13924t("") : c8354n0;
        int i14 = 0;
        while (true) {
            if (i14 >= m13924t.f35982p) {
                i14 = Integer.MAX_VALUE;
                i11 = 0;
                break;
            } else {
                i11 = C0580u.m1423k(this.f2064p, (String) m13924t.get(i14), c0572m.f18687z);
                if (i11 > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.f2056u = i14;
        this.f2057v = i11;
        int i15 = str2 != null ? 1088 : c0572m.f18684w;
        int i16 = this.f2064p.f18556f;
        AbstractC8350l0 abstractC8350l0 = C0580u.f2083k;
        int bitCount = (i16 == 0 || i16 != i15) ? Integer.bitCount(i15 & i16) : Integer.MAX_VALUE;
        this.f2058w = bitCount;
        this.f2060y = (this.f2064p.f18556f & 1088) != 0;
        int m1423k = C0580u.m1423k(this.f2064p, str, C0580u.m1424n(str) == null);
        this.f2059x = m1423k;
        boolean z8 = i11 > 0 || (c8354n0.isEmpty() && bitCount > 0) || this.f2054s || (this.f2055t && m1423k > 0);
        if (AbstractC7166j.m12516j(i10, c0572m.f2043t0) && z8) {
            i12 = 1;
        }
        this.f2052q = i12;
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: a */
    public final int mo1387a() {
        return this.f2052q;
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ boolean mo1388b(AbstractC0578s abstractC0578s) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0576q c0576q) {
        AbstractC8304C mo13892d = AbstractC8304C.f35887a.mo13892d(this.f2053r, c0576q.f2053r);
        Integer valueOf = Integer.valueOf(this.f2056u);
        Integer valueOf2 = Integer.valueOf(c0576q.f2056u);
        C8348k0 c8348k0 = C8348k0.f35964o;
        AbstractC8304C mo13891c = mo13892d.mo13891c(valueOf, valueOf2, c8348k0);
        int i8 = this.f2057v;
        AbstractC8304C mo13889a = mo13891c.mo13889a(i8, c0576q.f2057v);
        int i9 = this.f2058w;
        AbstractC8304C mo13892d2 = mo13889a.mo13889a(i9, c0576q.f2058w).mo13892d(this.f2054s, c0576q.f2054s);
        Boolean valueOf3 = Boolean.valueOf(this.f2055t);
        Boolean valueOf4 = Boolean.valueOf(c0576q.f2055t);
        if (i8 == 0) {
            c8348k0 = C8348k0.f35963n;
        }
        AbstractC8304C mo13889a2 = mo13892d2.mo13891c(valueOf3, valueOf4, c8348k0).mo13889a(this.f2059x, c0576q.f2059x);
        if (i9 == 0) {
            mo13889a2 = mo13889a2.mo13893e(this.f2060y, c0576q.f2060y);
        }
        return mo13889a2.mo13894f();
    }
}
