package p008B;

import p062H0.InterfaceC1401p0;
import p244c1.InterfaceC6447b;
import p295i0.AbstractC7737p;

/* renamed from: B.k0 */
/* loaded from: classes.dex */
public final class C0239k0 extends AbstractC7737p implements InterfaceC1401p0 {

    /* renamed from: A */
    public boolean f804A;

    /* renamed from: z */
    public float f805z;

    @Override // p062H0.InterfaceC1401p0
    /* renamed from: k */
    public final Object mo489k(InterfaceC6447b interfaceC6447b, Object obj) {
        C0259u0 c0259u0 = obj instanceof C0259u0 ? (C0259u0) obj : null;
        if (c0259u0 == null) {
            c0259u0 = new C0259u0();
        }
        c0259u0.f864a = this.f805z;
        c0259u0.f865b = this.f804A;
        return c0259u0;
    }
}
