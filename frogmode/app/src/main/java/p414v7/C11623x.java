package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.x */
/* loaded from: classes.dex */
public final class C11623x extends AbstractC11577V {

    /* renamed from: c */
    public static final C11623x f49283c = new C11623x(C11624y.f49284a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        float[] fArr = (float[]) obj;
        AbstractC5444k.m9028h(fArr, "<this>");
        return fArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11622w c11622w = (C11622w) obj;
        AbstractC5444k.m9028h(c11622w, "builder");
        c11622w.m18868e(interfaceC11321a.mo16097x(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        float[] fArr = (float[]) obj;
        AbstractC5444k.m9028h(fArr, "<this>");
        return new C11622w(fArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new float[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        float[] fArr = (float[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(fArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16159u(this.f49208b, i9, fArr[i9]);
        }
    }
}
