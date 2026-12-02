package p193W4;

import p017C.C0404d;
import p041E6.C0900B;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: W4.b2 */
/* loaded from: classes3.dex */
public final class C5331b2 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f21589m;

    /* renamed from: n */
    public final /* synthetic */ boolean f21590n;

    /* renamed from: o */
    public final /* synthetic */ C5274J f21591o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f21592p;

    public /* synthetic */ C5331b2(boolean z8, C5274J c5274j, InterfaceC5040a interfaceC5040a, int i8) {
        this.f21589m = i8;
        this.f21590n = z8;
        this.f21591o = c5274j;
        this.f21592p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f21589m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    boolean z8 = this.f21590n;
                    String str = z8 ? "Sharper images, more data and memory" : "Fast, lighter page loading";
                    c5155q.m8506Y(-1633490746);
                    final C5274J c5274j = this.f21591o;
                    boolean m8524i = c5155q.m8524i(c5274j);
                    final InterfaceC5040a interfaceC5040a = this.f21592p;
                    boolean m8520g = m8524i | c5155q.m8520g(interfaceC5040a);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        final int i8 = 0;
                        m8497O = new InterfaceC5042c() { // from class: W4.a2
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj4) {
                                int i9 = i8;
                                boolean booleanValue = ((Boolean) obj4).booleanValue();
                                switch (i9) {
                                    case 0:
                                        c5274j.f21300a.edit().putBoolean("high_quality", booleanValue).apply();
                                        interfaceC5040a.mo15a();
                                        break;
                                    default:
                                        c5274j.f21300a.edit().putBoolean("page_numbers", booleanValue).apply();
                                        interfaceC5040a.mo15a();
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7599e("High quality pages", z8, (InterfaceC5042c) m8497O, null, str, false, c5155q, 6, 40);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(-1633490746);
                    final C5274J c5274j2 = this.f21591o;
                    boolean m8524i2 = c5155q2.m8524i(c5274j2);
                    final InterfaceC5040a interfaceC5040a2 = this.f21592p;
                    boolean m8520g2 = m8524i2 | c5155q2.m8520g(interfaceC5040a2);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        final int i9 = 1;
                        m8497O2 = new InterfaceC5042c() { // from class: W4.a2
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj4) {
                                int i92 = i9;
                                boolean booleanValue = ((Boolean) obj4).booleanValue();
                                switch (i92) {
                                    case 0:
                                        c5274j2.f21300a.edit().putBoolean("high_quality", booleanValue).apply();
                                        interfaceC5040a2.mo15a();
                                        break;
                                    default:
                                        c5274j2.f21300a.edit().putBoolean("page_numbers", booleanValue).apply();
                                        interfaceC5040a2.mo15a();
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7599e("Show page numbers", this.f21590n, (InterfaceC5042c) m8497O2, null, "Keep your place in a chapter", false, c5155q2, 24582, 40);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
