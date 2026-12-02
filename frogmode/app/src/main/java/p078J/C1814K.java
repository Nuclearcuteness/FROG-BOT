package p078J;

import p041E6.C0900B;
import p095L.C2754g;
import p112N.C3122T;
import p162T.C4221B2;
import p162T.C4331a1;
import p162T.C4336b1;
import p162T.C4341c1;
import p162T.C4421s1;
import p162T.DialogC4326Z0;
import p162T.EnumC4226C2;
import p186V6.InterfaceC5040a;
import p189W0.C5200n;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p278g1.C7388o;
import p278g1.DialogC7390q;
import p293h7.AbstractC7635F;
import p322k7.C9501Y;
import p322k7.InterfaceC9494Q;
import p340m7.C10207e;
import p342n0.C10257p;
import p407v.C11363c;

/* renamed from: J.K */
/* loaded from: classes3.dex */
public final class C1814K extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f6503n;

    /* renamed from: o */
    public final /* synthetic */ Object f6504o;

    /* renamed from: p */
    public final /* synthetic */ Object f6505p;

    /* renamed from: q */
    public final /* synthetic */ Object f6506q;

    /* renamed from: r */
    public final /* synthetic */ Object f6507r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1814K(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        super(0);
        this.f6503n = i8;
        this.f6504o = obj;
        this.f6505p = obj2;
        this.f6506q = obj3;
        this.f6507r = obj4;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        InterfaceC9494Q m4937i;
        switch (this.f6503n) {
            case 0:
                if (!((C1860h0) this.f6504o).m3919b()) {
                    ((C10257p) this.f6505p).m16366b();
                }
                int i8 = ((C5200n) this.f6506q).f20944d;
                if (i8 != 7 && i8 != 8 && (m4937i = ((C2754g) this.f6507r).m4937i()) != null) {
                    ((C9501Y) m4937i).m15741r(C0900B.f3255a);
                }
                break;
            case 1:
                C4221B2 c4221b2 = (C4221B2) this.f6504o;
                EnumC4226C2 enumC4226C2 = (EnumC4226C2) c4221b2.f15815b.f17955g.getValue();
                EnumC4226C2 enumC4226C22 = EnumC4226C2.f15831n;
                C10207e c10207e = (C10207e) this.f6505p;
                if (enumC4226C2 == enumC4226C22) {
                    if (c4221b2.f15815b.m7678d().f17818a.containsKey(EnumC4226C2.f15832o)) {
                        AbstractC7635F.m13243x(c10207e, null, null, new C4331a1((C11363c) this.f6506q, null), 3);
                        AbstractC7635F.m13243x(c10207e, null, null, new C4336b1(c4221b2, null), 3);
                        break;
                    }
                }
                AbstractC7635F.m13243x(c10207e, null, null, new C4341c1(c4221b2, null), 3).mo13205q(new C3122T(1, (InterfaceC5040a) this.f6507r));
            case 2:
                ((DialogC4326Z0) this.f6504o).m7452e((InterfaceC5040a) this.f6505p, (C4421s1) this.f6506q, (EnumC6458m) this.f6507r);
                break;
            default:
                ((DialogC7390q) this.f6504o).m12767f((InterfaceC5040a) this.f6505p, (C7388o) this.f6506q, (EnumC6458m) this.f6507r);
                break;
        }
        return C0900B.f3255a;
    }
}
