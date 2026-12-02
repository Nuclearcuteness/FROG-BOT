package p414v7;

import p041E6.C0924w;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.l0 */
/* loaded from: classes.dex */
public final class C11605l0 extends AbstractC11577V {

    /* renamed from: c */
    public static final C11605l0 f49249c = new C11605l0(C11607m0.f49251a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        long[] jArr = ((C0924w) obj).f3289m;
        AbstractC5444k.m9028h(jArr, "$this$collectionSize");
        return jArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11603k0 c11603k0 = (C11603k0) obj;
        AbstractC5444k.m9028h(c11603k0, "builder");
        c11603k0.m18864e(interfaceC11321a.mo16092p(this.f49208b, i8).mo15790e());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        return new C11603k0(((C0924w) obj).f3289m);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new C0924w(new long[0]);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        long[] jArr = ((C0924w) obj).f3289m;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16157o(this.f49208b, i9).mo15813w(jArr[i9]);
        }
    }
}
