package p414v7;

import p041E6.C0927z;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.o0 */
/* loaded from: classes.dex */
public final class C11611o0 extends AbstractC11577V {

    /* renamed from: c */
    public static final C11611o0 f49258c = new C11611o0(C11613p0.f49261a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        short[] sArr = ((C0927z) obj).f3292m;
        AbstractC5444k.m9028h(sArr, "$this$collectionSize");
        return sArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11609n0 c11609n0 = (C11609n0) obj;
        AbstractC5444k.m9028h(c11609n0, "builder");
        c11609n0.m18866e(interfaceC11321a.mo16092p(this.f49208b, i8).mo15785B());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        return new C11609n0(((C0927z) obj).f3292m);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new C0927z(new short[0]);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        short[] sArr = ((C0927z) obj).f3292m;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16157o(this.f49208b, i9).mo15804g(sArr[i9]);
        }
    }
}
