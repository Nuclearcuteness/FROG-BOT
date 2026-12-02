package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.f */
/* loaded from: classes.dex */
public final class C11592f extends AbstractC11577V {

    /* renamed from: c */
    public static final C11592f f49229c = new C11592f(C11594g.f49231a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC5444k.m9028h(zArr, "<this>");
        return zArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11590e c11590e = (C11590e) obj;
        AbstractC5444k.m9028h(c11590e, "builder");
        c11590e.m18860e(interfaceC11321a.mo16088f(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC5444k.m9028h(zArr, "<this>");
        return new C11590e(zArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new boolean[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(zArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16148C(this.f49208b, i9, zArr[i9]);
        }
    }
}
