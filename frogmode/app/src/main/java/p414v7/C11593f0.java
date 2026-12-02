package p414v7;

import p041E6.C0920s;
import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.f0 */
/* loaded from: classes.dex */
public final class C11593f0 extends AbstractC11577V {

    /* renamed from: c */
    public static final C11593f0 f49230c = new C11593f0(C11595g0.f49233a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        byte[] bArr = ((C0920s) obj).f3285m;
        AbstractC5444k.m9028h(bArr, "$this$collectionSize");
        return bArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11591e0 c11591e0 = (C11591e0) obj;
        AbstractC5444k.m9028h(c11591e0, "builder");
        c11591e0.m18861e(interfaceC11321a.mo16092p(this.f49208b, i8).mo15798y());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        return new C11591e0(((C0920s) obj).f3285m);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new C0920s(new byte[0]);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        byte[] bArr = ((C0920s) obj).f3285m;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16157o(this.f49208b, i9).mo15806k(bArr[i9]);
        }
    }
}
