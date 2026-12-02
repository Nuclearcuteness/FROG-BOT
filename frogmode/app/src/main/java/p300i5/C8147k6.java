package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;

/* renamed from: i5.k6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8147k6 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34723m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f34724n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f34725o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f34726p;

    public /* synthetic */ C8147k6(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, int i8) {
        this.f34723m = i8;
        this.f34724n = interfaceC5122Z;
        this.f34725o = interfaceC5122Z2;
        this.f34726p = c5130d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f34726p;
        InterfaceC5122Z interfaceC5122Z = this.f34725o;
        InterfaceC5122Z interfaceC5122Z2 = this.f34724n;
        switch (this.f34723m) {
            case 0:
                float f8 = AbstractC8197p6.f35031a;
                Long l8 = (Long) interfaceC5122Z2.getValue();
                if (l8 != null) {
                    long longValue = l8.longValue();
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) interfaceC5122Z.getValue();
                    if (interfaceC5042c != null) {
                        interfaceC5042c.mo350c(Long.valueOf(longValue));
                    }
                }
                interfaceC5122Z2.setValue(null);
                AbstractC8197p6.m13781d(c5130d0, 0);
                break;
            default:
                if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(null);
                    c5130d0.m8390g(c5130d0.m8389f() + 1);
                    if (c5130d0.m8389f() == 3) {
                        interfaceC5122Z2.setValue(Boolean.TRUE);
                        break;
                    }
                }
                break;
        }
        return c0900b;
    }
}
