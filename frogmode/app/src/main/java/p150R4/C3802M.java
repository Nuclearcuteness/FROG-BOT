package p150R4;

import p008B.AbstractC0203L;
import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p340m7.C10207e;
import p437y4.C12189b;
import p446z4.EnumC12436d;

/* renamed from: R4.M */
/* loaded from: classes3.dex */
public final class C3802M implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f13769m;

    /* renamed from: n */
    public final /* synthetic */ EnumC12436d f13770n;

    /* renamed from: o */
    public final /* synthetic */ Integer f13771o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f13772p;

    /* renamed from: q */
    public final /* synthetic */ boolean f13773q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f13774r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f13775s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f13776t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f13777u;

    /* renamed from: v */
    public final /* synthetic */ int f13778v;

    /* renamed from: w */
    public final /* synthetic */ C10207e f13779w;

    public C3802M(boolean z8, EnumC12436d enumC12436d, Integer num, C5130d0 c5130d0, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8, C10207e c10207e) {
        this.f13769m = z8;
        this.f13770n = enumC12436d;
        this.f13771o = num;
        this.f13772p = c5130d0;
        this.f13773q = z9;
        this.f13774r = interfaceC5122Z;
        this.f13775s = interfaceC5040a;
        this.f13776t = interfaceC5122Z2;
        this.f13777u = interfaceC5122Z3;
        this.f13778v = i8;
        this.f13779w = c10207e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (r5 == null) goto L14;
     */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        String valueOf;
        Object obj4;
        boolean z9;
        Integer num;
        String str;
        InterfaceC5040a interfaceC5040a;
        boolean z10;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1135870251);
            boolean z11 = this.f13769m;
            InterfaceC5122Z interfaceC5122Z = this.f13777u;
            if (z11) {
                EnumC12436d enumC12436d = this.f13770n;
                String str2 = enumC12436d.f52431m;
                AbstractC4537L.m7584b(0, 2, c5155q, null, AbstractC5147m.m8443n("Set the count on ", str2, ". Lowering it is allowed; the status stays as it is."));
                final Integer num2 = this.f13771o;
                final C5130d0 c5130d0 = this.f13772p;
                if (num2 != null) {
                    int intValue2 = num2.intValue();
                    valueOf = c5130d0.m8389f() + " / " + intValue2;
                }
                valueOf = String.valueOf(c5130d0.m8389f());
                c5155q.m8506Y(-1633490746);
                boolean m8520g = c5155q.m8520g(c5130d0) | c5155q.m8520g(num2);
                Object m8497O = c5155q.m8497O();
                Object obj5 = C5145l.f20694a;
                if (m8520g || m8497O == obj5) {
                    final int i8 = 0;
                    m8497O = new InterfaceC5040a() { // from class: R4.K
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            switch (i8) {
                                case 0:
                                    AbstractC3780G1.m7008X(num2, c5130d0, -1);
                                    break;
                                case 1:
                                    AbstractC3780G1.m7008X(num2, c5130d0, 1);
                                    break;
                                case 2:
                                    AbstractC3780G1.m7008X(num2, c5130d0, -10);
                                    break;
                                default:
                                    AbstractC3780G1.m7008X(num2, c5130d0, 10);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                boolean m8520g2 = c5155q.m8520g(c5130d0) | c5155q.m8520g(num2);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj5) {
                    final int i9 = 1;
                    m8497O2 = new InterfaceC5040a() { // from class: R4.K
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            switch (i9) {
                                case 0:
                                    AbstractC3780G1.m7008X(num2, c5130d0, -1);
                                    break;
                                case 1:
                                    AbstractC3780G1.m7008X(num2, c5130d0, 1);
                                    break;
                                case 2:
                                    AbstractC3780G1.m7008X(num2, c5130d0, -10);
                                    break;
                                default:
                                    AbstractC3780G1.m7008X(num2, c5130d0, 10);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O2;
                c5155q.m8536q(false);
                boolean z12 = this.f13773q;
                if (z12 || c5130d0.m8389f() <= 0) {
                    obj4 = obj5;
                    z9 = false;
                } else {
                    obj4 = obj5;
                    z9 = true;
                }
                if (z12 || (num2 != null && c5130d0.m8389f() >= num2.intValue())) {
                    num = num2;
                    str = valueOf;
                    interfaceC5040a = interfaceC5040a3;
                    z10 = false;
                } else {
                    num = num2;
                    str = valueOf;
                    interfaceC5040a = interfaceC5040a3;
                    z10 = true;
                }
                Object obj6 = obj4;
                final Integer num3 = num;
                AbstractC4537L.m7589g("Episodes watched", str, interfaceC5040a2, interfaceC5040a, null, null, null, z9, z10, c5155q, 6, 112);
                c5155q.m8506Y(-1633490746);
                boolean m8520g3 = c5155q.m8520g(c5130d0) | c5155q.m8520g(num3);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g3 || m8497O3 == obj6) {
                    final int i10 = 2;
                    m8497O3 = new InterfaceC5040a() { // from class: R4.K
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            switch (i10) {
                                case 0:
                                    AbstractC3780G1.m7008X(num3, c5130d0, -1);
                                    break;
                                case 1:
                                    AbstractC3780G1.m7008X(num3, c5130d0, 1);
                                    break;
                                case 2:
                                    AbstractC3780G1.m7008X(num3, c5130d0, -10);
                                    break;
                                default:
                                    AbstractC3780G1.m7008X(num3, c5130d0, 10);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q.m8525i0(m8497O3);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O3;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1633490746);
                boolean m8520g4 = c5155q.m8520g(c5130d0) | c5155q.m8520g(num3);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g4 || m8497O4 == obj6) {
                    final int i11 = 3;
                    m8497O4 = new InterfaceC5040a() { // from class: R4.K
                        @Override // p186V6.InterfaceC5040a
                        /* renamed from: a */
                        public final Object mo15a() {
                            switch (i11) {
                                case 0:
                                    AbstractC3780G1.m7008X(num3, c5130d0, -1);
                                    break;
                                case 1:
                                    AbstractC3780G1.m7008X(num3, c5130d0, 1);
                                    break;
                                case 2:
                                    AbstractC3780G1.m7008X(num3, c5130d0, -10);
                                    break;
                                default:
                                    AbstractC3780G1.m7008X(num3, c5130d0, 10);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q.m8525i0(m8497O4);
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O4;
                c5155q.m8536q(false);
                AbstractC4537L.m7589g("By ten", "", interfaceC5040a4, interfaceC5040a5, null, "−10", "+10", !z12 && c5130d0.m8389f() > 0, !z12 && (num3 == null || c5130d0.m8389f() < num3.intValue()), c5155q, 1769526, 16);
                InterfaceC5122Z interfaceC5122Z2 = this.f13774r;
                C12189b c12189b = (C12189b) interfaceC5122Z2.getValue();
                String m513n = (c12189b == null || c5130d0.m8389f() != c12189b.f51443a) ? AbstractC0203L.m513n("Save ", c5130d0.m8389f(), " episodes") : "No change";
                String m8443n = AbstractC5147m.m8443n("Sent to your ", str2, " list");
                InterfaceC5122Z interfaceC5122Z3 = this.f13776t;
                boolean booleanValue = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                boolean z13 = !z12;
                c5155q.m8506Y(-1224400529);
                interfaceC5122Z = interfaceC5122Z;
                boolean m8520g5 = c5155q.m8520g(c5130d0) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8522h(z12) | c5155q.m8520g(this.f13775s) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8516e(enumC12436d.ordinal()) | c5155q.m8516e(this.f13778v);
                C10207e c10207e = this.f13779w;
                boolean m8524i = m8520g5 | c5155q.m8524i(c10207e);
                Object m8497O5 = c5155q.m8497O();
                if (m8524i || m8497O5 == obj6) {
                    m8497O5 = new C3798L(this.f13773q, this.f13775s, enumC12436d, this.f13778v, c10207e, interfaceC5122Z2, this.f13772p, interfaceC5122Z3, this.f13777u);
                    c5155q.m8525i0(m8497O5);
                }
                z8 = false;
                c5155q.m8536q(false);
                AbstractC4537L.m7588f(m513n, false, (InterfaceC5040a) ((AbstractC5442i) m8497O5), null, m8443n, z13, booleanValue, false, true, null, c5155q, 100663344, 648);
                c5155q = c5155q;
            } else {
                z8 = false;
            }
            c5155q.m8536q(z8);
            String str3 = (String) interfaceC5122Z.getValue();
            if (str3 != null) {
                AbstractC4582z.m7610i(str3, null, EnumC4526A.f17482o, c5155q, 384, 2);
            }
        }
        return C0900B.f3255a;
    }
}
