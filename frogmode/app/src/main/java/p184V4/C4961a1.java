package p184V4;

import p407v.InterfaceC11381l;
import p432y.C11995c;
import p432y.InterfaceC11998d;

/* renamed from: V4.a1 */
/* loaded from: classes3.dex */
public final class C4961a1 implements InterfaceC11998d {

    /* renamed from: b */
    public final float f19949b;

    public C4961a1(float f8) {
        this.f19949b = f8;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: a */
    public final float mo2064a(float f8, float f9, float f10) {
        float f11 = 2;
        float f12 = this.f19949b;
        if (f9 > f10 - (f11 * f12)) {
            f12 = 0.0f;
        }
        float f13 = f8 - f12;
        float f14 = f10 - (f11 * f12);
        float f15 = f9 + f13;
        if (f13 >= 0.0f && f15 <= f14) {
            return 0.0f;
        }
        if (f13 < 0.0f && f15 > f14) {
            return 0.0f;
        }
        float f16 = f15 - f14;
        return Math.abs(f13) < Math.abs(f16) ? f13 : f16;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: b */
    public final InterfaceC11381l mo2065b() {
        InterfaceC11998d.f50655a.getClass();
        return C11995c.f50645b;
    }
}
