package p361p2;

import java.util.List;
import java.util.Map;
import p172U1.C4701n;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;

/* renamed from: p2.l */
/* loaded from: classes3.dex */
public final class C10571l extends AbstractC10575p {

    /* renamed from: d */
    public final int f44825d;

    /* renamed from: e */
    public final long f44826e;

    /* renamed from: f */
    public final boolean f44827f;

    /* renamed from: g */
    public final boolean f44828g;

    /* renamed from: h */
    public final long f44829h;

    /* renamed from: i */
    public final boolean f44830i;

    /* renamed from: j */
    public final int f44831j;

    /* renamed from: k */
    public final long f44832k;

    /* renamed from: l */
    public final int f44833l;

    /* renamed from: m */
    public final long f44834m;

    /* renamed from: n */
    public final long f44835n;

    /* renamed from: o */
    public final boolean f44836o;

    /* renamed from: p */
    public final boolean f44837p;

    /* renamed from: q */
    public final C4701n f44838q;

    /* renamed from: r */
    public final AbstractC8318Q f44839r;

    /* renamed from: s */
    public final AbstractC8318Q f44840s;

    /* renamed from: t */
    public final AbstractC8321U f44841t;

    /* renamed from: u */
    public final long f44842u;

    /* renamed from: v */
    public final C10570k f44843v;

    /* renamed from: w */
    public final AbstractC8318Q f44844w;

    public C10571l(int i8, String str, List list, long j8, boolean z8, long j9, boolean z9, int i9, long j10, int i10, long j11, long j12, boolean z10, boolean z11, boolean z12, C4701n c4701n, List list2, List list3, C10570k c10570k, Map map, List list4) {
        super(str, list, z10);
        this.f44825d = i8;
        this.f44829h = j9;
        this.f44828g = z8;
        this.f44830i = z9;
        this.f44831j = i9;
        this.f44832k = j10;
        this.f44833l = i10;
        this.f44834m = j11;
        this.f44835n = j12;
        this.f44836o = z11;
        this.f44837p = z12;
        this.f44838q = c4701n;
        this.f44839r = AbstractC8318Q.m13922p(list2);
        this.f44840s = AbstractC8318Q.m13922p(list3);
        this.f44841t = AbstractC8321U.m13932a(map);
        this.f44844w = AbstractC8318Q.m13922p(list4);
        if (!list3.isEmpty()) {
            C10566g c10566g = (C10566g) AbstractC8367u.m13987p(list3);
            this.f44842u = c10566g.f44813q + c10566g.f44811o;
        } else if (list2.isEmpty()) {
            this.f44842u = 0L;
        } else {
            C10568i c10568i = (C10568i) AbstractC8367u.m13987p(list2);
            this.f44842u = c10568i.f44813q + c10568i.f44811o;
        }
        this.f44826e = j8 != -9223372036854775807L ? j8 >= 0 ? Math.min(this.f44842u, j8) : Math.max(0L, this.f44842u + j8) : -9223372036854775807L;
        this.f44827f = j8 >= 0;
        this.f44843v = c10570k;
    }

    @Override // p395t2.InterfaceC10998u
    /* renamed from: a */
    public final Object mo15049a(List list) {
        return this;
    }
}
