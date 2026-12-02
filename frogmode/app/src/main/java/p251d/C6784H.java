package p251d;

import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import p070I0.C1633q;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;

/* renamed from: d.H */
/* loaded from: classes.dex */
public final class C6784H implements InterfaceC6228u, InterfaceC6793c {

    /* renamed from: m */
    public final AbstractC2997b f27215m;

    /* renamed from: n */
    public final AbstractC6778B f27216n;

    /* renamed from: o */
    public C6785I f27217o;

    /* renamed from: p */
    public final /* synthetic */ C6786J f27218p;

    public C6784H(C6786J c6786j, AbstractC2997b abstractC2997b, AbstractC6778B abstractC6778B) {
        AbstractC5444k.m9028h(abstractC6778B, "onBackPressedCallback");
        this.f27218p = c6786j;
        this.f27215m = abstractC2997b;
        this.f27216n = abstractC6778B;
        abstractC2997b.mo5282a(this);
    }

    @Override // p251d.InterfaceC6793c
    public final void cancel() {
        this.f27215m.mo5286e(this);
        this.f27216n.f27203b.remove(this);
        C6785I c6785i = this.f27217o;
        if (c6785i != null) {
            c6785i.cancel();
        }
        this.f27217o = null;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        if (enumC6222o != EnumC6222o.ON_START) {
            if (enumC6222o != EnumC6222o.ON_STOP) {
                if (enumC6222o == EnumC6222o.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                C6785I c6785i = this.f27217o;
                if (c6785i != null) {
                    c6785i.cancel();
                    return;
                }
                return;
            }
        }
        C6786J c6786j = this.f27218p;
        AbstractC6778B abstractC6778B = this.f27216n;
        c6786j.getClass();
        AbstractC5444k.m9028h(abstractC6778B, "onBackPressedCallback");
        c6786j.f27222b.addLast(abstractC6778B);
        C6785I c6785i2 = new C6785I(c6786j, abstractC6778B);
        abstractC6778B.f27203b.add(c6785i2);
        c6786j.m12115e();
        abstractC6778B.f27204c = new C1633q(0, c6786j, C6786J.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 6);
        this.f27217o = c6785i2;
    }
}
