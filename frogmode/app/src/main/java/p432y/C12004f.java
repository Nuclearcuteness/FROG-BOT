package p432y;

import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11401v;
import p407v.InterfaceC11381l;

/* renamed from: y.f */
/* loaded from: classes.dex */
public final class C12004f implements InterfaceC11998d {

    /* renamed from: b */
    public final C11326B0 f50668b = AbstractC11365d.m18587r(125, 0, new C11401v(0.25f, 0.1f, 0.25f, 1.0f), 2);

    @Override // p432y.InterfaceC11998d
    /* renamed from: a */
    public final float mo2064a(float f8, float f9, float f10) {
        float abs = Math.abs((f9 + f8) - f8);
        float f11 = (0.3f * f10) - (0.0f * abs);
        float f12 = f10 - f11;
        if ((abs <= f10) && f12 < abs) {
            f11 = f10 - abs;
        }
        return f8 - f11;
    }

    @Override // p432y.InterfaceC11998d
    /* renamed from: b */
    public final InterfaceC11381l mo2065b() {
        return this.f50668b;
    }
}
