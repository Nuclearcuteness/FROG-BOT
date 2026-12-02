package p277g0;

import p188W.C5131e;

/* renamed from: g0.B */
/* loaded from: classes.dex */
public abstract class AbstractC7342B implements InterfaceC7341A {

    /* renamed from: m */
    public final C5131e f30125m = new C5131e(0);

    /* renamed from: d */
    public final boolean m12672d(int i8) {
        return (i8 & this.f30125m.get()) != 0;
    }

    /* renamed from: e */
    public final void m12673e(int i8) {
        C5131e c5131e;
        int i9;
        do {
            c5131e = this.f30125m;
            i9 = c5131e.get();
            if ((i9 & i8) != 0) {
                return;
            }
        } while (!c5131e.compareAndSet(i9, i9 | i8));
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: h */
    public /* synthetic */ AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        return null;
    }
}
