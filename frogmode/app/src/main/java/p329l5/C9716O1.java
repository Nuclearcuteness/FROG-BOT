package p329l5;

import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p150R4.C3903j0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p320k5.C9180U6;
import p333m0.AbstractC10102f;
import p333m0.C10100d;
import p333m0.C10101e;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10524d;
import p359p0.C10532h;
import p359p0.C10535k;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10739a;
import p377r0.C10740b;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;

/* renamed from: l5.O1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9716O1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f41046m;

    /* renamed from: n */
    public final /* synthetic */ boolean f41047n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f41048o;

    public /* synthetic */ C9716O1(C9180U6 c9180u6, boolean z8, int i8) {
        this.f41046m = i8;
        this.f41048o = c9180u6;
        this.f41047n = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C9180U6 c9180u6 = this.f41048o;
        switch (this.f41046m) {
            case 0:
                C10101e c10101e = (C10101e) obj;
                AbstractC5444k.m9028h(c10101e, "$this$drawWithCache");
                float mo615b = c10101e.mo615b() * 9;
                float mo615b2 = c10101e.mo615b() * ((float) 1.4d);
                final C10746h c10746h = new C10746h(mo615b2, 0.0f, 0, 0, 30);
                final C10535k m15961w = AbstractC9778V1.m15961w(c10101e.f43267m.mo2995c(), mo615b, true, 0.0f);
                final C10535k m15961w2 = AbstractC9778V1.m15961w(c10101e.f43267m.mo2995c(), mo615b, true, mo615b2 / 2.0f);
                final float mo615b3 = c10101e.mo615b() * ((float) 2.5d);
                final C9180U6 c9180u62 = this.f41048o;
                final boolean z8 = this.f41047n;
                return c10101e.m16032a(new C10100d(new InterfaceC5042c() { // from class: l5.Q1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj2) {
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj2;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$onDrawBehind");
                        C9180U6 c9180u63 = c9180u62;
                        AbstractC10303E.m16456j(interfaceC10742d, C10535k.this, C10548x.m17061c(0.8f, c9180u63.f38627h), null, 60);
                        AbstractC10303E.m16456j(interfaceC10742d, m15961w2, C10548x.m17061c(0.75f, c9180u63.f38620a), c10746h, 52);
                        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
                        float f8 = mo615b3;
                        float f9 = m16552b - (f8 / 2.0f);
                        interfaceC10742d.mo2897Q(c9180u63.f38621b, AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.56f, f9), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.8f, f9), f8, (r19 & 16) != 0 ? 0 : 0);
                        if (z8) {
                            float f10 = 9;
                            AbstractC10303E.m16451e(interfaceC10742d, c9180u63.f38622c, interfaceC10742d.mo627y(4), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) - interfaceC10742d.mo627y(f10), interfaceC10742d.mo627y(f10)), null, 120);
                        }
                        return C0900B.f3255a;
                    }
                }, 0));
            case 1:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.5f;
                float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
                boolean z9 = this.f41047n;
                float f8 = m16552b * (z9 ? 0.36f : 0.48f);
                float m16554d = C10336f.m16554d(interfaceC10742d.mo2902c());
                AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(0.13f, c9180u6.f38620a), 0.38f * m16554d, AbstractC10102f.m16042I(m16555e, f8), new C10746h(interfaceC10742d.mo627y((float) 1.2d), 0.0f, 0, 0, 30), 104);
                long j8 = c9180u6.f38621b;
                float f9 = 1;
                AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(0.11f, j8), 0.29f * m16554d, AbstractC10102f.m16042I(m16555e, f8), new C10746h(interfaceC10742d.mo627y(f9), 0.0f, 0, 0, 30), 104);
                AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(0.08f, c9180u6.f38622c), m16554d * 0.2f, AbstractC10102f.m16042I(m16555e, f8), new C10746h(interfaceC10742d.mo627y((float) 0.8d), 0.0f, 0, 0, 30), 104);
                interfaceC10742d.mo2897Q(C10548x.m17061c(0.16f, c9180u6.f38620a), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.06f, f8), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d.mo2902c()) * 0.94f, f8), interfaceC10742d.mo627y(f9), (r19 & 16) != 0 ? 0 : 0);
                interfaceC10742d.mo2897Q(C10548x.m17061c(0.12f, j8), AbstractC10102f.m16042I(m16555e, C10336f.m16552b(interfaceC10742d.mo2902c()) * 0.08f), AbstractC10102f.m16042I(m16555e, C10336f.m16552b(interfaceC10742d.mo2902c()) * (z9 ? 0.67f : 0.89f)), interfaceC10742d.mo627y(f9), (r19 & 16) != 0 ? 0 : 0);
                return C0900B.f3255a;
            default:
                C10101e c10101e2 = (C10101e) obj;
                AbstractC5444k.m9028h(c10101e2, "$this$drawWithCache");
                int m16555e2 = (int) (C10336f.m16555e(c10101e2.f43267m.mo2995c()) / 6.0f);
                if (m16555e2 < 1) {
                    m16555e2 = 1;
                }
                int m16552b2 = (int) (C10336f.m16552b(c10101e2.f43267m.mo2995c()) / 6.0f);
                if (m16552b2 < 1) {
                    m16552b2 = 1;
                }
                long m16043J = AbstractC10102f.m16043J(m16555e2, m16552b2);
                C10532h m16897g = AbstractC10513V.m16897g(m16555e2, m16552b2, 0, 28);
                C10740b c10740b = new C10740b();
                EnumC6458m layoutDirection = c10101e2.f43267m.getLayoutDirection();
                C10524d m16891a = AbstractC10513V.m16891a(m16897g);
                C10739a c10739a = c10740b.f45700m;
                InterfaceC6447b interfaceC6447b = c10739a.f45696a;
                EnumC6458m enumC6458m = c10739a.f45697b;
                InterfaceC10545u interfaceC10545u = c10739a.f45698c;
                long j9 = c10739a.f45699d;
                c10739a.f45696a = c10101e2;
                c10739a.f45697b = layoutDirection;
                c10739a.f45698c = m16891a;
                c10739a.f45699d = m16043J;
                m16891a.mo17011m();
                AbstractC10303E.m16458l(c10740b, c9180u6.f38625f, 0L, 0L, 0.0f, null, 0, 126);
                C10548x c10548x = new C10548x(c9180u6.f38626g);
                long j10 = C10548x.f44720h;
                AbstractC10303E.m16457k(c10740b, C2792A.m5117w(AbstractC1148q.m2345h0(c10548x, new C10548x(j10)), AbstractC10102f.m16042I(C10336f.m16555e(m16043J) * 0.1f, 0.0f), C10336f.m16553c(m16043J) * 0.75f, 8), 0L, 0L, 0.0f, null, null, 126);
                long j11 = c9180u6.f38620a;
                AbstractC10303E.m16457k(c10740b, C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.11f, j11)), new C10548x(j10)), AbstractC10102f.m16042I(C10336f.m16555e(m16043J), C10336f.m16552b(m16043J) * 0.34f), C10336f.m16553c(m16043J) * 0.5f, 8), 0L, 0L, 0.0f, null, null, 126);
                AbstractC10303E.m16457k(c10740b, C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.07f, c9180u6.f38621b)), new C10548x(j10)), AbstractC10102f.m16042I(0.0f, C10336f.m16552b(m16043J) * 0.9f), C10336f.m16553c(m16043J) * 0.45f, 8), 0L, 0L, 0.0f, null, null, 126);
                m16891a.mo17009k();
                c10739a.f45696a = interfaceC6447b;
                c10739a.f45697b = enumC6458m;
                c10739a.f45698c = interfaceC10545u;
                c10739a.f45699d = j9;
                return c10101e2.m16032a(new C10100d(new C3903j0(m16897g, AbstractC3487a.m6332g((int) C10336f.m16555e(c10101e2.f43267m.mo2995c()), (int) C10336f.m16552b(c10101e2.f43267m.mo2995c())), this.f41047n, c10101e2.mo615b() * 46, C10548x.m17061c(0.035f, j11)), 0));
        }
    }

    public /* synthetic */ C9716O1(boolean z8, C9180U6 c9180u6) {
        this.f41046m = 1;
        this.f41047n = z8;
        this.f41048o = c9180u6;
    }
}
