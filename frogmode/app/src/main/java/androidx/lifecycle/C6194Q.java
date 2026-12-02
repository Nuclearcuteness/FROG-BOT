package androidx.lifecycle;

import java.io.Closeable;
import p073I3.C1760f;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.Q */
/* loaded from: classes.dex */
public final class C6194Q implements InterfaceC6228u, Closeable, AutoCloseable {

    /* renamed from: m */
    public final String f24829m;

    /* renamed from: n */
    public final C6193P f24830n;

    /* renamed from: o */
    public boolean f24831o;

    public C6194Q(String str, C6193P c6193p) {
        this.f24829m = str;
        this.f24830n = c6193p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        if (enumC6222o == EnumC6222o.ON_DESTROY) {
            this.f24831o = false;
            interfaceC6230w.mo3697h().mo5286e(this);
        }
    }

    /* renamed from: l */
    public final void m10571l(C1760f c1760f, AbstractC2997b abstractC2997b) {
        AbstractC5444k.m9028h(c1760f, "registry");
        AbstractC5444k.m9028h(abstractC2997b, "lifecycle");
        if (this.f24831o) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f24831o = true;
        abstractC2997b.mo5282a(this);
        c1760f.m3841c(this.f24829m, this.f24830n.f24828e);
    }
}
