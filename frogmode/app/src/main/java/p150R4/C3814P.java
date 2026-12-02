package p150R4;

import p008B.C0183B;
import p039E4.AbstractC0802E;
import p041E6.C0900B;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p241b7.C6433e;
import p340m7.C10207e;
import p446z4.EnumC12436d;

/* renamed from: R4.P */
/* loaded from: classes3.dex */
public final class C3814P implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f13835m = 1;

    /* renamed from: n */
    public final /* synthetic */ EnumC12436d f13836n;

    /* renamed from: o */
    public final /* synthetic */ Double f13837o;

    /* renamed from: p */
    public final /* synthetic */ boolean f13838p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f13839q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f13840r;

    /* renamed from: s */
    public final /* synthetic */ int f13841s;

    /* renamed from: t */
    public final /* synthetic */ C10207e f13842t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f13843u;

    public C3814P(EnumC12436d enumC12436d, Double d8, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8, C10207e c10207e, InterfaceC5040a interfaceC5040a) {
        this.f13836n = enumC12436d;
        this.f13837o = d8;
        this.f13838p = z8;
        this.f13839q = interfaceC5122Z;
        this.f13840r = interfaceC5122Z2;
        this.f13841s = i8;
        this.f13842t = c10207e;
        this.f13843u = interfaceC5040a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8;
        C6433e c6433e;
        String str;
        EnumC12436d enumC12436d;
        switch (this.f13835m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    Double d8 = this.f13837o;
                    String str2 = d8 != null ? "Remove score" : null;
                    c5155q.m8506Y(-1224400529);
                    boolean z8 = this.f13838p;
                    boolean m8522h = c5155q.m8522h(z8) | c5155q.m8520g(d8);
                    final InterfaceC5122Z interfaceC5122Z = this.f13839q;
                    boolean m8520g = m8522h | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(this.f13840r);
                    final EnumC12436d enumC12436d2 = this.f13836n;
                    boolean m8516e = m8520g | c5155q.m8516e(enumC12436d2.ordinal()) | c5155q.m8516e(this.f13841s);
                    final C10207e c10207e = this.f13842t;
                    boolean m8524i = m8516e | c5155q.m8524i(c10207e) | c5155q.m8520g(this.f13843u);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        final boolean z9 = this.f13838p;
                        final Double d9 = this.f13837o;
                        final int i9 = this.f13841s;
                        final InterfaceC5122Z interfaceC5122Z2 = this.f13840r;
                        final InterfaceC5040a interfaceC5040a = this.f13843u;
                        InterfaceC5040a interfaceC5040a2 = new InterfaceC5040a() { // from class: R4.O
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                EnumC12436d enumC12436d3 = enumC12436d2;
                                C10207e c10207e2 = c10207e;
                                InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
                                InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z2;
                                InterfaceC5040a interfaceC5040a3 = interfaceC5040a;
                                boolean z10 = z9;
                                AbstractC3780G1.m7009Y(i9, 0, interfaceC5040a3, interfaceC5122Z3, interfaceC5122Z4, d9, c10207e2, enumC12436d3, z10);
                                return C0900B.f3255a;
                            }
                        };
                        c5155q.m8525i0(interfaceC5040a2);
                        m8497O = interfaceC5040a2;
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    AbstractC4582z.m7606e(null, str2, d8 != null ? interfaceC5040a3 : null, "Close", this.f13843u, !z8, null, null, c5155q, 3072, 193);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    EnumC12436d enumC12436d3 = this.f13836n;
                    AbstractC4537L.m7584b(0, 2, c5155q2, null, "Score this season on ".concat(enumC12436d3.f52431m));
                    Double d10 = this.f13837o;
                    if (d10 != null) {
                        Double d11 = d10.doubleValue() % 1.0d == 0.0d ? d10 : null;
                        if (d11 != null) {
                            i8 = (int) d11.doubleValue();
                            c5155q2.m8506Y(46902735);
                            c6433e = new C6433e(10, AbstractC5779a.m9606z(10, 1, -1), -1);
                            while (c6433e.f25940o) {
                                int mo2221a = c6433e.mo2221a();
                                String valueOf = String.valueOf(mo2221a);
                                String m1839e = AbstractC0802E.m1839e(mo2221a);
                                Double d12 = this.f13837o;
                                boolean m9022b = AbstractC5444k.m9022b(d12, mo2221a);
                                InterfaceC5122Z interfaceC5122Z3 = this.f13839q;
                                Integer num = (Integer) interfaceC5122Z3.getValue();
                                boolean z10 = num != null && num.intValue() == mo2221a;
                                boolean z11 = this.f13838p;
                                boolean z12 = !z11;
                                boolean z13 = mo2221a == i8;
                                c5155q2.m8506Y(-1224400529);
                                boolean m8522h2 = c5155q2.m8522h(z11) | c5155q2.m8520g(d12) | c5155q2.m8520g(interfaceC5122Z3);
                                InterfaceC5122Z interfaceC5122Z4 = this.f13840r;
                                boolean m8520g2 = m8522h2 | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8516e(enumC12436d3.ordinal());
                                int i10 = this.f13841s;
                                boolean m8516e2 = m8520g2 | c5155q2.m8516e(i10);
                                C10207e c10207e2 = this.f13842t;
                                boolean m8524i2 = m8516e2 | c5155q2.m8524i(c10207e2);
                                InterfaceC5040a interfaceC5040a4 = this.f13843u;
                                boolean m8520g3 = m8524i2 | c5155q2.m8520g(interfaceC5040a4) | c5155q2.m8516e(mo2221a);
                                Object m8497O2 = c5155q2.m8497O();
                                if (m8520g3 || m8497O2 == C5145l.f20694a) {
                                    C3818Q c3818q = new C3818Q(mo2221a, i10, interfaceC5040a4, interfaceC5122Z3, interfaceC5122Z4, d12, c10207e2, enumC12436d3, z11);
                                    enumC12436d = enumC12436d3;
                                    c5155q2.m8525i0(c3818q);
                                    m8497O2 = c3818q;
                                } else {
                                    enumC12436d = enumC12436d3;
                                }
                                c5155q2.m8536q(false);
                                AbstractC4537L.m7588f(valueOf, m9022b, (InterfaceC5040a) m8497O2, null, m1839e, z12, z10, false, z13, null, c5155q2, 0, 648);
                                c6433e = c6433e;
                                enumC12436d3 = enumC12436d;
                            }
                            c5155q2.m8536q(false);
                            str = (String) this.f13840r.getValue();
                            if (str != null) {
                                AbstractC4582z.m7610i(str, null, EnumC4526A.f17482o, c5155q2, 384, 2);
                            }
                        }
                    }
                    i8 = 7;
                    c5155q2.m8506Y(46902735);
                    c6433e = new C6433e(10, AbstractC5779a.m9606z(10, 1, -1), -1);
                    while (c6433e.f25940o) {
                    }
                    c5155q2.m8536q(false);
                    str = (String) this.f13840r.getValue();
                    if (str != null) {
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C3814P(boolean z8, Double d8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, EnumC12436d enumC12436d, int i8, C10207e c10207e, InterfaceC5040a interfaceC5040a) {
        this.f13838p = z8;
        this.f13837o = d8;
        this.f13839q = interfaceC5122Z;
        this.f13840r = interfaceC5122Z2;
        this.f13836n = enumC12436d;
        this.f13841s = i8;
        this.f13842t = c10207e;
        this.f13843u = interfaceC5040a;
    }
}
