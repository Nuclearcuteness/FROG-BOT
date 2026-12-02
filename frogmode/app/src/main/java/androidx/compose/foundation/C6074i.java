package androidx.compose.foundation;

import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p415w.C11633D0;
import p432y.EnumC11999d0;

/* renamed from: androidx.compose.foundation.i */
/* loaded from: classes.dex */
public final class C6074i extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ C11633D0 f24372n;

    /* renamed from: o */
    public final /* synthetic */ boolean f24373o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6074i(C11633D0 c11633d0, boolean z8) {
        super(3);
        this.f24372n = c11633d0;
        this.f24373o = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(1478351300);
        C11633D0 c11633d0 = this.f24372n;
        boolean z8 = this.f24373o;
        InterfaceC7738q mo483j = AbstractC10102f.m16077y0(new ScrollSemanticsElement(c11633d0, z8), c11633d0, z8 ? EnumC11999d0.f50656m : EnumC11999d0.f50657n, true, false, null, c11633d0.f49303c, null, c5155q, 64).mo483j(new ScrollingLayoutElement(c11633d0, z8));
        c5155q.m8536q(false);
        return mo483j;
    }
}
