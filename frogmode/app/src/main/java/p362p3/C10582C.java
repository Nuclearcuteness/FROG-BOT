package p362p3;

import java.util.List;
import p003A2.C0070g0;
import p029D2.C0585z;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.C5642y;
import p271f3.AbstractC7166j;

/* renamed from: p3.C */
/* loaded from: classes3.dex */
public final class C10582C {

    /* renamed from: a */
    public final /* synthetic */ int f44947a;

    /* renamed from: b */
    public final List f44948b;

    /* renamed from: c */
    public final InterfaceC1724I[] f44949c;

    /* renamed from: d */
    public final C0585z f44950d;

    public C10582C(int i8, List list) {
        this.f44947a = i8;
        switch (i8) {
            case 1:
                this.f44948b = list;
                this.f44949c = new InterfaceC1724I[list.size()];
                C0585z c0585z = new C0585z(new C0070g0(23, this));
                this.f44950d = c0585z;
                c0585z.m1445l(3);
                break;
            default:
                this.f44948b = list;
                this.f44949c = new InterfaceC1724I[list.size()];
                this.f44950d = new C0585z(new C0070g0(22, this));
                break;
        }
    }

    /* renamed from: a */
    public void m17102a(long j8, C5642y c5642y) {
        if (c5642y.m9410a() < 9) {
            return;
        }
        int m9420n = c5642y.m9420n();
        int m9420n2 = c5642y.m9420n();
        int m9396B = c5642y.m9396B();
        if (m9420n == 434 && m9420n2 == 1195456820 && m9396B == 3) {
            this.f44950d.m1434a(j8, c5642y);
        }
    }

    /* renamed from: b */
    public final void m17103b(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        switch (this.f44947a) {
            case 0:
                int i8 = 0;
                while (true) {
                    InterfaceC1724I[] interfaceC1724IArr = this.f44949c;
                    if (i8 >= interfaceC1724IArr.length) {
                        break;
                    } else {
                        c10585f.m17104a();
                        c10585f.m17105b();
                        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 3);
                        C4711s c4711s = (C4711s) this.f44948b.get(i8);
                        String str = c4711s.f18564n;
                        AbstractC3489c.m6488y("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
                        String str2 = c4711s.f18551a;
                        if (str2 == null) {
                            c10585f.m17105b();
                            str2 = c10585f.f44977e;
                        }
                        C4709r c4709r = new C4709r();
                        c4709r.f18468a = str2;
                        c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                        c4709r.f18480m = AbstractC4668T.m7742q(str);
                        c4709r.f18472e = c4711s.f18555e;
                        c4709r.f18471d = c4711s.f18554d;
                        c4709r.f18463J = c4711s.f18545K;
                        c4709r.f18483p = c4711s.f18567q;
                        AbstractC7166j.m12523q(c4709r, mo233B);
                        interfaceC1724IArr[i8] = mo233B;
                        i8++;
                    }
                }
                break;
            default:
                int i9 = 0;
                while (true) {
                    InterfaceC1724I[] interfaceC1724IArr2 = this.f44949c;
                    if (i9 >= interfaceC1724IArr2.length) {
                        break;
                    } else {
                        c10585f.m17104a();
                        c10585f.m17105b();
                        InterfaceC1724I mo233B2 = interfaceC1745q.mo233B(c10585f.f44976d, 3);
                        C4711s c4711s2 = (C4711s) this.f44948b.get(i9);
                        String str3 = c4711s2.f18564n;
                        AbstractC3489c.m6488y("Invalid closed caption MIME type provided: " + str3, "application/cea-608".equals(str3) || "application/cea-708".equals(str3));
                        C4709r c4709r2 = new C4709r();
                        c10585f.m17105b();
                        c4709r2.f18468a = c10585f.f44977e;
                        c4709r2.f18479l = AbstractC4668T.m7742q("video/mp2t");
                        c4709r2.f18480m = AbstractC4668T.m7742q(str3);
                        c4709r2.f18472e = c4711s2.f18555e;
                        c4709r2.f18471d = c4711s2.f18554d;
                        c4709r2.f18463J = c4711s2.f18545K;
                        c4709r2.f18483p = c4711s2.f18567q;
                        AbstractC7166j.m12523q(c4709r2, mo233B2);
                        interfaceC1724IArr2[i9] = mo233B2;
                        i9++;
                    }
                }
                break;
        }
    }
}
