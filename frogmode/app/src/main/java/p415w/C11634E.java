package p415w;

import p000A.InterfaceC0012m;
import p062H0.C1353I;
import p062H0.InterfaceC1400p;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p377r0.C10740b;

/* renamed from: w.E */
/* loaded from: classes3.dex */
public final class C11634E extends AbstractC7737p implements InterfaceC1400p {

    /* renamed from: A */
    public boolean f49309A;

    /* renamed from: B */
    public boolean f49310B;

    /* renamed from: C */
    public boolean f49311C;

    /* renamed from: z */
    public final InterfaceC0012m f49312z;

    public C11634E(InterfaceC0012m interfaceC0012m) {
        this.f49312z = interfaceC0012m;
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    public final void mo877d(C1353I c1353i) {
        c1353i.m2900a();
        boolean z8 = this.f49309A;
        C10740b c10740b = c1353i.f4678m;
        if (z8) {
            AbstractC10303E.m16458l(c1353i, C10548x.m17061c(0.3f, C10548x.f44714b), 0L, c10740b.f45701n.m11270B(), 0.0f, null, 0, 122);
        } else if (this.f49310B || this.f49311C) {
            AbstractC10303E.m16458l(c1353i, C10548x.m17061c(0.1f, C10548x.f44714b), 0L, c10740b.f45701n.m11270B(), 0.0f, null, 0, 122);
        }
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        AbstractC7635F.m13243x(m13357m0(), null, null, new C11632D(this, null), 3);
    }
}
