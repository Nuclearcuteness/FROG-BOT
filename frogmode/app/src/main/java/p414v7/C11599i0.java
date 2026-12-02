package p414v7;

import p041E6.C0922u;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.i0 */
/* loaded from: classes.dex */
public final class C11599i0 extends AbstractC11577V {

    /* renamed from: c */
    public static final C11599i0 f49240c = new C11599i0(C11601j0.f49243a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        int[] iArr = ((C0922u) obj).f3287m;
        AbstractC5444k.m9028h(iArr, "$this$collectionSize");
        return iArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11597h0 c11597h0 = (C11597h0) obj;
        AbstractC5444k.m9028h(c11597h0, "builder");
        c11597h0.m18863e(interfaceC11321a.mo16092p(this.f49208b, i8).mo15797v());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        return new C11597h0(((C0922u) obj).f3287m);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new C0922u(new int[0]);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        int[] iArr = ((C0922u) obj).f3287m;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16157o(this.f49208b, i9).mo15809p(iArr[i9]);
        }
    }
}
