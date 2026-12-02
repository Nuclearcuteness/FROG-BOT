package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.m */
/* loaded from: classes.dex */
public final class C11606m extends AbstractC11577V {

    /* renamed from: c */
    public static final C11606m f49250c = new C11606m(C11608n.f49253a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        char[] cArr = (char[]) obj;
        AbstractC5444k.m9028h(cArr, "<this>");
        return cArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11604l c11604l = (C11604l) obj;
        AbstractC5444k.m9028h(c11604l, "builder");
        c11604l.m18865e(interfaceC11321a.mo16079A(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        char[] cArr = (char[]) obj;
        AbstractC5444k.m9028h(cArr, "<this>");
        return new C11604l(cArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new char[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        char[] cArr = (char[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(cArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16146A(this.f49208b, i9, cArr[i9]);
        }
    }
}
