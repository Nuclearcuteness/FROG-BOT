package p141Q4;

import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.C10101e;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10334d;
import p350o0.C10335e;
import p359p0.AbstractC10510S;
import p359p0.AbstractC10513V;
import p359p0.C10509Q;
import p359p0.C10535k;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p377r0.C10746h;

/* renamed from: Q4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3680d implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13365m;

    /* renamed from: n */
    public final /* synthetic */ float f13366n;

    /* renamed from: o */
    public final /* synthetic */ float f13367o;

    /* renamed from: p */
    public final /* synthetic */ Object f13368p;

    public /* synthetic */ C3680d(float f8, float f9, int i8, Object obj) {
        this.f13365m = i8;
        this.f13366n = f8;
        this.f13368p = obj;
        this.f13367o = f9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C10335e c10335e;
        switch (this.f13365m) {
            case 0:
                C1353I c1353i = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i, "$this$onDrawWithContent");
                c1353i.m2900a();
                float f8 = this.f13366n;
                if (f8 > 0.0f) {
                    long j8 = AbstractC3682f.f13378h;
                    AbstractC10303E.m16456j(c1353i, (C10535k) this.f13368p, C10548x.m17061c(C10548x.m17063e(j8) * f8, j8), new C10746h(this.f13367o, 0.0f, 0, 0, 30), 52);
                }
                return C0900B.f3255a;
            default:
                C10101e c10101e = (C10101e) obj;
                AbstractC5444k.m9028h(c10101e, "$this$drawWithCache");
                float mo615b = c10101e.mo615b() * AbstractC3682f.f13377g;
                float mo615b2 = (mo615b / 2) + (c10101e.mo615b() * this.f13366n);
                AbstractC10510S mo1084x = ((InterfaceC10521b0) this.f13368p).mo1084x(c10101e.f43267m.mo2995c(), c10101e.f43267m.getLayoutDirection(), c10101e);
                if (mo1084x instanceof C10509Q) {
                    C10335e c10335e2 = ((C10509Q) mo1084x).f44624a;
                    c10335e = new C10335e(c10335e2.f44139a - mo615b2, c10335e2.f44140b - mo615b2, c10335e2.f44141c + mo615b2, c10335e2.f44142d + mo615b2, AbstractC3682f.m6849b(mo615b2, c10335e2.f44143e), AbstractC3682f.m6849b(mo615b2, c10335e2.f44144f), AbstractC3682f.m6849b(mo615b2, c10335e2.f44145g), AbstractC3682f.m6849b(mo615b2, c10335e2.f44146h));
                } else {
                    C10334d mo16879a = mo1084x.mo16879a();
                    float f9 = mo16879a.f44135a - mo615b2;
                    float f10 = mo16879a.f44136b - mo615b2;
                    float f11 = mo16879a.f44137c + mo615b2;
                    float f12 = mo16879a.f44138d + mo615b2;
                    long j9 = AbstractC10331a.f44127a;
                    c10335e = new C10335e(f9, f10, f11, f12, j9, j9, j9, j9);
                }
                C10535k m16899i = AbstractC10513V.m16899i();
                AbstractC10303E.m16450d(m16899i, c10335e);
                return c10101e.m16032a(new C3680d(this.f13367o, mo615b, 0, m16899i));
        }
    }
}
