package p251d;

import p050F6.C1144m;
import p195W6.AbstractC5444k;

/* renamed from: d.I */
/* loaded from: classes.dex */
public final class C6785I implements InterfaceC6793c {

    /* renamed from: m */
    public final AbstractC6778B f27219m;

    /* renamed from: n */
    public final /* synthetic */ C6786J f27220n;

    public C6785I(C6786J c6786j, AbstractC6778B abstractC6778B) {
        AbstractC5444k.m9028h(abstractC6778B, "onBackPressedCallback");
        this.f27220n = c6786j;
        this.f27219m = abstractC6778B;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [V6.a, W6.i] */
    @Override // p251d.InterfaceC6793c
    public final void cancel() {
        C6786J c6786j = this.f27220n;
        C1144m c1144m = c6786j.f27222b;
        AbstractC6778B abstractC6778B = this.f27219m;
        c1144m.remove(abstractC6778B);
        if (AbstractC5444k.m9023c(c6786j.f27223c, abstractC6778B)) {
            abstractC6778B.mo3597a();
            c6786j.f27223c = null;
        }
        abstractC6778B.f27203b.remove(this);
        ?? r02 = abstractC6778B.f27204c;
        if (r02 != 0) {
            r02.mo15a();
        }
        abstractC6778B.f27204c = null;
    }
}
