package p239b5;

import p041E6.C0900B;
import p100L4.C2826L0;
import p100L4.C2880c2;
import p100L4.EnumC2938t;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;

/* renamed from: b5.u0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6416u0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f25898m;

    /* renamed from: n */
    public final /* synthetic */ boolean f25899n;

    public /* synthetic */ C6416u0(int i8, boolean z8) {
        this.f25898m = i8;
        this.f25899n = z8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = this.f25899n;
        switch (this.f25898m) {
            case 0:
                InterfaceC6350B interfaceC6350B = z8 ? C6425z.f25928a : C6348A.f25651a;
                C6349A0 c6349a0 = C6349A0.f25652a;
                C6349A0.m10962d(new C6421x(null, interfaceC6350B));
                return c0900b;
            case 1:
                C2880c2 c2880c2 = C2880c2.f10210a;
                EnumC2938t enumC2938t = z8 ? EnumC2938t.f10613o : EnumC2938t.f10614p;
                C9528m0 c9528m0 = C2880c2.f10192W1;
                c9528m0.getClass();
                c9528m0.m15773k(null, enumC2938t);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2826L0(enumC2938t, null), 3);
                return c0900b;
            default:
                return AbstractC5157r.m8564S(Boolean.valueOf(z8), C5112U.f20651r);
        }
    }
}
