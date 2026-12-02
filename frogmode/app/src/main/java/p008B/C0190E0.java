package p008B;

import p062H0.InterfaceC1401p0;
import p244c1.InterfaceC6447b;
import p295i0.AbstractC7737p;
import p295i0.C7729h;

/* renamed from: B.E0 */
/* loaded from: classes3.dex */
public final class C0190E0 extends AbstractC7737p implements InterfaceC1401p0 {

    /* renamed from: z */
    public C7729h f659z;

    @Override // p062H0.InterfaceC1401p0
    /* renamed from: k */
    public final Object mo489k(InterfaceC6447b interfaceC6447b, Object obj) {
        C0259u0 c0259u0 = obj instanceof C0259u0 ? (C0259u0) obj : null;
        if (c0259u0 == null) {
            c0259u0 = new C0259u0();
        }
        c0259u0.f866c = new C0189E(this.f659z);
        return c0259u0;
    }
}
