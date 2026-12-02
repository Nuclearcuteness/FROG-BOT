package p068H7;

import java.io.IOException;
import p034D7.AbstractC0640a;
import p195W6.AbstractC5444k;
import p195W6.C5457x;

/* renamed from: H7.j */
/* loaded from: classes.dex */
public final class C1500j extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ int f5261e;

    /* renamed from: f */
    public final /* synthetic */ Object f5262f;

    /* renamed from: g */
    public final /* synthetic */ Object f5263g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1500j(String str, Object obj, Object obj2, int i8) {
        super(str, true);
        this.f5261e = i8;
        this.f5262f = obj;
        this.f5263g = obj2;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        long m3195a;
        int i8;
        C1516z[] c1516zArr;
        switch (this.f5261e) {
            case 0:
                C1508r c1508r = (C1508r) this.f5262f;
                c1508r.f5296m.mo2017a(c1508r, (C1489E) ((C5457x) this.f5263g).f22113m);
                return -1L;
            default:
                C1503m c1503m = (C1503m) this.f5262f;
                C1489E c1489e = (C1489E) this.f5263g;
                C5457x c5457x = new C5457x();
                C1508r c1508r2 = (C1508r) c1503m.f5272o;
                synchronized (c1508r2.f5293I) {
                    synchronized (c1508r2) {
                        try {
                            C1489E c1489e2 = c1508r2.f5287C;
                            C1489E c1489e3 = new C1489E();
                            c1489e3.m3196b(c1489e2);
                            c1489e3.m3196b(c1489e);
                            c5457x.f22113m = c1489e3;
                            m3195a = c1489e3.m3195a() - c1489e2.m3195a();
                            if (m3195a != 0 && !c1508r2.f5297n.isEmpty()) {
                                c1516zArr = (C1516z[]) c1508r2.f5297n.values().toArray(new C1516z[0]);
                                C1489E c1489e4 = (C1489E) c5457x.f22113m;
                                AbstractC5444k.m9028h(c1489e4, "<set-?>");
                                c1508r2.f5287C = c1489e4;
                                c1508r2.f5305v.m1499c(new C1500j(c1508r2.f5298o + " onSettings", c1508r2, c5457x, 0), 0L);
                            }
                            c1516zArr = null;
                            C1489E c1489e42 = (C1489E) c5457x.f22113m;
                            AbstractC5444k.m9028h(c1489e42, "<set-?>");
                            c1508r2.f5287C = c1489e42;
                            c1508r2.f5305v.m1499c(new C1500j(c1508r2.f5298o + " onSettings", c1508r2, c5457x, 0), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        c1508r2.f5293I.m3184b((C1489E) c5457x.f22113m);
                    } catch (IOException e3) {
                        c1508r2.m3231b(2, 2, e3);
                    }
                }
                if (c1516zArr == null) {
                    return -1L;
                }
                for (C1516z c1516z : c1516zArr) {
                    synchronized (c1516z) {
                        c1516z.f5344f += m3195a;
                        if (m3195a > 0) {
                            c1516z.notifyAll();
                        }
                    }
                }
                return -1L;
        }
    }
}
