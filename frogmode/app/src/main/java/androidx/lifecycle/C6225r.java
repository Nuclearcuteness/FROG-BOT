package androidx.lifecycle;

import p093K6.InterfaceC2723j;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: androidx.lifecycle.r */
/* loaded from: classes.dex */
public final class C6225r implements InterfaceC6228u, InterfaceC7631D {

    /* renamed from: m */
    public final AbstractC2997b f24884m;

    /* renamed from: n */
    public final InterfaceC2723j f24885n;

    public C6225r(AbstractC2997b abstractC2997b, InterfaceC2723j interfaceC2723j) {
        AbstractC5444k.m9028h(interfaceC2723j, "coroutineContext");
        this.f24884m = abstractC2997b;
        this.f24885n = interfaceC2723j;
        if (abstractC2997b.mo5283b() == EnumC6223p.f24876m) {
            AbstractC7635F.m13227h(interfaceC2723j, null);
        }
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        AbstractC2997b abstractC2997b = this.f24884m;
        if (abstractC2997b.mo5283b().compareTo(EnumC6223p.f24876m) <= 0) {
            abstractC2997b.mo5286e(this);
            AbstractC7635F.m13227h(this.f24885n, null);
        }
    }

    @Override // p293h7.InterfaceC7631D
    /* renamed from: l */
    public final InterfaceC2723j mo3532l() {
        return this.f24885n;
    }
}
