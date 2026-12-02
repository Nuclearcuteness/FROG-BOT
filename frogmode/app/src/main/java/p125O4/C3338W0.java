package p125O4;

import p041E6.C0900B;
import p109M4.C3057n0;
import p195W6.AbstractC5444k;
import p293h7.C7703r;
import p349o.AbstractC10303E;
import p411v3.C11478N;
import p411v3.C11480P;
import p411v3.C11501f0;
import p411v3.C11512l;
import p411v3.InterfaceC11505h0;

/* renamed from: O4.W0 */
/* loaded from: classes3.dex */
public final class C3338W0 implements InterfaceC11505h0 {

    /* renamed from: a */
    public final /* synthetic */ C7703r f12011a;

    /* renamed from: b */
    public final /* synthetic */ C3374e0 f12012b;

    public C3338W0(C7703r c7703r, C3374e0 c3374e0) {
        this.f12011a = c7703r;
        this.f12012b = c3374e0;
    }

    @Override // p411v3.InterfaceC11505h0
    /* renamed from: a */
    public final void mo5929a(C11512l c11512l, C11480P c11480p) {
        AbstractC5444k.m9028h(c11512l, "composition");
        this.f12011a.m13344c0(C0900B.f3255a);
    }

    @Override // p411v3.InterfaceC11505h0
    /* renamed from: b */
    public final void mo5930b(C11512l c11512l, C11501f0 c11501f0, C11501f0 c11501f02) {
        AbstractC5444k.m9028h(c11512l, "composition");
        AbstractC5444k.m9028h(c11501f0, "originalTransformationRequest");
        C3057n0 c3057n0 = C3057n0.f11008a;
        C3374e0 c3374e0 = this.f12012b;
        StringBuilder sb = new StringBuilder("Episode export re-encoding id=");
        sb.append(c3374e0.f12175a);
        sb.append(" audio=");
        sb.append(c11501f02.f48873b);
        sb.append(" video=");
        AbstractC10303E.m16442F(sb, c11501f02.f48874c, c3057n0);
    }

    @Override // p411v3.InterfaceC11505h0
    /* renamed from: c */
    public final void mo5931c(C11512l c11512l, C11480P c11480p, C11478N c11478n) {
        AbstractC5444k.m9028h(c11512l, "composition");
        this.f12011a.m13318n0(c11478n);
    }
}
