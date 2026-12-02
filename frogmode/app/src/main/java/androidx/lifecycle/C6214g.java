package androidx.lifecycle;

import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.g */
/* loaded from: classes.dex */
public final class C6214g implements InterfaceC6228u {

    /* renamed from: m */
    public final InterfaceC6211e f24870m;

    /* renamed from: n */
    public final InterfaceC6228u f24871n;

    public C6214g(InterfaceC6211e interfaceC6211e, InterfaceC6228u interfaceC6228u) {
        AbstractC5444k.m9028h(interfaceC6211e, "defaultLifecycleObserver");
        this.f24870m = interfaceC6211e;
        this.f24871n = interfaceC6228u;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        int i8 = AbstractC6213f.f24869a[enumC6222o.ordinal()];
        InterfaceC6211e interfaceC6211e = this.f24870m;
        switch (i8) {
            case 1:
                interfaceC6211e.mo1350e(interfaceC6230w);
                break;
            case 2:
                interfaceC6211e.mo1352q(interfaceC6230w);
                break;
            case 3:
                interfaceC6211e.mo1348b(interfaceC6230w);
                break;
            case 4:
                interfaceC6211e.mo1351m(interfaceC6230w);
                break;
            case 5:
                interfaceC6211e.mo1353t(interfaceC6230w);
                break;
            case 6:
                interfaceC6211e.mo1349c(interfaceC6230w);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC6228u interfaceC6228u = this.f24871n;
        if (interfaceC6228u != null) {
            interfaceC6228u.mo368i(interfaceC6230w, enumC6222o);
        }
    }
}
