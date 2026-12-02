package p136P7;

import p195W6.AbstractC5444k;

/* renamed from: P7.r */
/* loaded from: classes.dex */
public abstract class AbstractC3596r implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final InterfaceC3575K f13009m;

    public AbstractC3596r(InterfaceC3575K interfaceC3575K) {
        AbstractC5444k.m9028h(interfaceC3575K, "delegate");
        this.f13009m = interfaceC3575K;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f13009m.mo1176a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13009m.close();
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    public long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        return this.f13009m.mo1177d(c3588j, j8);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f13009m + ')';
    }
}
