package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.J */
/* loaded from: classes.dex */
public final class C11566J extends AbstractC11577V {

    /* renamed from: c */
    public static final C11566J f49183c = new C11566J(C11567K.f49184a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        long[] jArr = (long[]) obj;
        AbstractC5444k.m9028h(jArr, "<this>");
        return jArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11565I c11565i = (C11565I) obj;
        AbstractC5444k.m9028h(c11565i, "builder");
        c11565i.m18849e(interfaceC11321a.mo16091o(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        long[] jArr = (long[]) obj;
        AbstractC5444k.m9028h(jArr, "<this>");
        return new C11565I(jArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new long[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        long[] jArr = (long[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(jArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16147B(this.f49208b, i9, jArr[i9]);
        }
    }
}
