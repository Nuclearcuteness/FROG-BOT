package p184V4;

import p407v.InterfaceC11381l;
import p432y.C11995c;
import p432y.InterfaceC11998d;

/* renamed from: V4.Z0 */
/* loaded from: classes3.dex */
public final class C4958Z0 implements InterfaceC11998d {

    /* renamed from: b */
    public final float f19941b;

    public C4958Z0(float f8) {
        this.f19941b = f8;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: a */
    public final float mo2064a(float f8, float f9, float f10) {
        float f11 = this.f19941b;
        float f12 = f10 - f11;
        if (f9 < f12) {
            f11 += (f12 - f9) / 2.0f;
        }
        return f8 - f11;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: b */
    public final InterfaceC11381l mo2065b() {
        InterfaceC11998d.f50655a.getClass();
        return C11995c.f50645b;
    }
}
