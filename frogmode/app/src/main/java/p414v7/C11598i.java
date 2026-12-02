package p414v7;

import p195W6.AbstractC5444k;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.i */
/* loaded from: classes.dex */
public final class C11598i extends AbstractC11577V {

    /* renamed from: c */
    public static final C11598i f49239c = new C11598i(C11600j.f49241a);

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC5444k.m9028h(bArr, "<this>");
        return bArr.length;
    }

    @Override // p414v7.AbstractC11610o, p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        C11596h c11596h = (C11596h) obj;
        AbstractC5444k.m9028h(c11596h, "builder");
        c11596h.m18862e(interfaceC11321a.mo16090m(this.f49208b, i8));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC5444k.m9028h(bArr, "<this>");
        return new C11596h(bArr);
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: j */
    public final Object mo18843j() {
        return new byte[0];
    }

    @Override // p414v7.AbstractC11577V
    /* renamed from: k */
    public final void mo18844k(InterfaceC11322b interfaceC11322b, Object obj, int i8) {
        byte[] bArr = (byte[]) obj;
        AbstractC5444k.m9028h(interfaceC11322b, "encoder");
        AbstractC5444k.m9028h(bArr, "content");
        for (int i9 = 0; i9 < i8; i9++) {
            interfaceC11322b.mo16161y(this.f49208b, i9, bArr[i9]);
        }
    }
}
