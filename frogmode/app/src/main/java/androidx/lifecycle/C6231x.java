package androidx.lifecycle;

import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.x */
/* loaded from: classes.dex */
public final class C6231x {

    /* renamed from: a */
    public EnumC6223p f24887a;

    /* renamed from: b */
    public InterfaceC6228u f24888b;

    /* renamed from: a */
    public final void m10600a(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        EnumC6223p m10599a = enumC6222o.m10599a();
        EnumC6223p enumC6223p = this.f24887a;
        AbstractC5444k.m9028h(enumC6223p, "state1");
        if (m10599a.compareTo(enumC6223p) < 0) {
            enumC6223p = m10599a;
        }
        this.f24887a = enumC6223p;
        this.f24888b.mo368i(interfaceC6230w, enumC6222o);
        this.f24887a = m10599a;
    }
}
