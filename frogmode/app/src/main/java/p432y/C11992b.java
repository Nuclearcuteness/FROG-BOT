package p432y;

import p407v.InterfaceC11381l;

/* renamed from: y.b */
/* loaded from: classes.dex */
public final class C11992b implements InterfaceC11998d {
    @Override // p432y.InterfaceC11998d
    /* renamed from: a */
    public final float mo2064a(float f8, float f9, float f10) {
        InterfaceC11998d.f50655a.getClass();
        float f11 = f9 + f8;
        if ((f8 >= 0.0f && f11 <= f10) || (f8 < 0.0f && f11 > f10)) {
            return 0.0f;
        }
        float f12 = f11 - f10;
        return Math.abs(f8) < Math.abs(f12) ? f8 : f12;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: b */
    public final InterfaceC11381l mo2065b() {
        InterfaceC11998d.f50655a.getClass();
        return C11995c.f50645b;
    }
}
