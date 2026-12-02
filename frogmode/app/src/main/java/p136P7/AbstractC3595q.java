package p136P7;

import p195W6.AbstractC5444k;

/* renamed from: P7.q */
/* loaded from: classes.dex */
public abstract class AbstractC3595q implements InterfaceC3573I, AutoCloseable {

    /* renamed from: m */
    public final InterfaceC3573I f13008m;

    public AbstractC3595q(InterfaceC3573I interfaceC3573I) {
        AbstractC5444k.m9028h(interfaceC3573I, "delegate");
        this.f13008m = interfaceC3573I;
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: a */
    public final C3577M mo2816a() {
        return this.f13008m.mo2816a();
    }

    @Override // p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13008m.close();
    }

    @Override // p136P7.InterfaceC3573I, java.io.Flushable
    public void flush() {
        this.f13008m.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f13008m + ')';
    }

    @Override // p136P7.InterfaceC3573I
    /* renamed from: x */
    public void mo1208x(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "source");
        this.f13008m.mo1208x(c3588j, j8);
    }
}
