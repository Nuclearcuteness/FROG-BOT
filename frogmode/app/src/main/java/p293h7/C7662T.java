package p293h7;

import p041E6.C0900B;
import p174U3.AbstractC4759u;

/* renamed from: h7.T */
/* loaded from: classes.dex */
public final class C7662T extends AbstractC7700p0 {

    /* renamed from: q */
    public final /* synthetic */ int f31481q;

    /* renamed from: r */
    public final Object f31482r;

    public /* synthetic */ C7662T(int i8, Object obj) {
        this.f31481q = i8;
        this.f31482r = obj;
    }

    @Override // p293h7.InterfaceC7686i0
    /* renamed from: c */
    public final void mo13259c(Throwable th) {
        switch (this.f31481q) {
            case 0:
                ((InterfaceC7660S) this.f31482r).mo13207a();
                break;
            case 1:
                ((InterfaceC7686i0) this.f31482r).mo13259c(th);
                break;
            case 2:
                Object m13339V = m13317k().m13339V();
                boolean z8 = m13339V instanceof C7707t;
                C7702q0 c7702q0 = (C7702q0) this.f31482r;
                if (!z8) {
                    c7702q0.mo623k(AbstractC7635F.m13214F(m13339V));
                    break;
                } else {
                    c7702q0.mo623k(AbstractC4759u.m7903z(((C7707t) m13339V).f31547a));
                    break;
                }
            default:
                ((C7691l) this.f31482r).mo623k(C0900B.f3255a);
                break;
        }
    }
}
