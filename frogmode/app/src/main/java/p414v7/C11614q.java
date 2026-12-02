package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.q */
/* loaded from: classes.dex */
public final class C11614q extends AbstractC11577V {

    /* renamed from: c */
    public static final C11614q f49263c = new C11614q(C11616r.f49266a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        double[] dArr = (double[]) obj;
        AbstractC5444k.m9028h(dArr, "<this>");
        return dArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11612p c11612p = (C11612p) obj;
        AbstractC5444k.m9028h(c11612p, "builder");
        c11612p.m18867e(interfaceC11321a.mo16094s(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        double[] dArr = (double[]) obj;
        AbstractC5444k.m9028h(dArr, "<this>");
        return new C11612p(dArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new double[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        double[] dArr = (double[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(dArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16160v(this.f49208b, i9, dArr[i9]);
        }
    }
}
