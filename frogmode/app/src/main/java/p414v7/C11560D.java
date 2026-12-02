package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.D */
/* loaded from: classes.dex */
public final class C11560D extends AbstractC11577V {

    /* renamed from: c */
    public static final C11560D f49172c = new C11560D(C11561E.f49173a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        int[] iArr = (int[]) obj;
        AbstractC5444k.m9028h(iArr, "<this>");
        return iArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11559C c11559c = (C11559C) obj;
        AbstractC5444k.m9028h(c11559c, "builder");
        c11559c.m18839e(interfaceC11321a.mo16096w(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        int[] iArr = (int[]) obj;
        AbstractC5444k.m9028h(iArr, "<this>");
        return new C11559C(iArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new int[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        int[] iArr = (int[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(iArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16158r(i9, iArr[i9], this.f49208b);
        }
    }
}
