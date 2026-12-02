package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.b0 */
/* loaded from: classes.dex */
public final class C11585b0 extends AbstractC11577V {

    /* renamed from: c */
    public static final C11585b0 f49217c = new C11585b0(C11587c0.f49219a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        short[] sArr = (short[]) obj;
        AbstractC5444k.m9028h(sArr, "<this>");
        return sArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11583a0 c11583a0 = (C11583a0) obj;
        AbstractC5444k.m9028h(c11583a0, "builder");
        c11583a0.m18859e(interfaceC11321a.mo16098z(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        short[] sArr = (short[]) obj;
        AbstractC5444k.m9028h(sArr, "<this>");
        return new C11583a0(sArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new short[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        short[] sArr = (short[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(sArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16155j(this.f49208b, i9, sArr[i9]);
        }
    }
}
