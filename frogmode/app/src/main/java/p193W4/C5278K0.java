package p193W4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p300i5.AbstractC8197p6;
import p395t2.AbstractC10980c;
import p396t3.C11122w;

/* renamed from: W4.K0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5278K0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f21312m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f21313n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f21314o;

    public /* synthetic */ C5278K0(InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, int i8) {
        this.f21312m = i8;
        this.f21313n = interfaceC5122Z;
        this.f21314o = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f21314o;
        InterfaceC5122Z interfaceC5122Z = this.f21313n;
        switch (this.f21312m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.TRUE);
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.TRUE);
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            case 2:
                float f8 = AbstractC8197p6.f35031a;
                interfaceC5122Z.setValue(null);
                AbstractC8197p6.m13781d(c5130d0, 0);
                break;
            case 3:
                C11122w c11122w = (C11122w) interfaceC5122Z.getValue();
                if (c11122w != null) {
                    int mo5704d = c11122w.mo5704d();
                    if (mo5704d == 0) {
                        r0 = 2;
                    } else if (mo5704d == 2) {
                        r0 = 1;
                    }
                    c5130d0.m8390g(r0);
                    c11122w.mo5714i(c5130d0.m8389f());
                    break;
                }
                break;
            case 4:
                Integer num = (Integer) interfaceC5122Z.getValue();
                c5130d0.m8390g(num != null ? num.intValue() : 0);
                break;
            case 5:
                interfaceC5122Z.setValue(Boolean.TRUE);
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
            default:
                interfaceC5122Z.setValue(Boolean.FALSE);
                AbstractC10980c.m17936r(c5130d0, 1);
                break;
        }
        return c0900b;
    }
}
