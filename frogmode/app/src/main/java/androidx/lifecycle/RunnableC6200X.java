package androidx.lifecycle;

import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.X */
/* loaded from: classes3.dex */
public final class RunnableC6200X implements Runnable {

    /* renamed from: m */
    public final C6232y f24848m;

    /* renamed from: n */
    public final EnumC6222o f24849n;

    /* renamed from: o */
    public boolean f24850o;

    public RunnableC6200X(C6232y c6232y, EnumC6222o enumC6222o) {
        AbstractC5444k.m9028h(c6232y, "registry");
        AbstractC5444k.m9028h(enumC6222o, "event");
        this.f24848m = c6232y;
        this.f24849n = enumC6222o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f24850o) {
            return;
        }
        this.f24848m.m10603k(this.f24849n);
        this.f24850o = true;
    }
}
