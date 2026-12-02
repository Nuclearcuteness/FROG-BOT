package p043F;

import p129P.AbstractC3487a;
import p407v.InterfaceC11381l;
import p432y.InterfaceC11998d;

/* renamed from: F.o */
/* loaded from: classes.dex */
public final class C0976o implements InterfaceC11998d {

    /* renamed from: b */
    public final C0966e f3544b;

    /* renamed from: c */
    public final InterfaceC11998d f3545c;

    /* renamed from: d */
    public final InterfaceC11381l f3546d;

    public C0976o(C0966e c0966e, InterfaceC11998d interfaceC11998d) {
        this.f3544b = c0966e;
        this.f3545c = interfaceC11998d;
        this.f3546d = interfaceC11998d.mo2065b();
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: a */
    public final float mo2064a(float f8, float f9, float f10) {
        float mo2064a = this.f3545c.mo2064a(f8, f9, f10);
        C0966e c0966e = this.f3544b;
        if (mo2064a == 0.0f) {
            int i8 = c0966e.f3446e;
            if (i8 == 0) {
                return 0.0f;
            }
            float f11 = i8 * (-1.0f);
            if (((Boolean) c0966e.f3440F.getValue()).booleanValue()) {
                f11 += c0966e.m2054n();
            }
            return AbstractC3487a.m6300D(f11, -f10, f10);
        }
        float f12 = c0966e.f3446e * (-1);
        while (mo2064a > 0.0f && f12 < mo2064a) {
            f12 += c0966e.m2054n();
        }
        while (mo2064a < 0.0f && f12 > mo2064a) {
            f12 -= c0966e.m2054n();
        }
        return f12;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: b */
    public final InterfaceC11381l mo2065b() {
        return this.f3546d;
    }
}
