package p128O7;

import java.io.Closeable;
import java.util.zip.Inflater;
import p136P7.AbstractC3580b;
import p136P7.C3588j;
import p136P7.C3599u;

/* renamed from: O7.c */
/* loaded from: classes.dex */
public final class C3478c implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final boolean f12595m;

    /* renamed from: n */
    public final C3588j f12596n;

    /* renamed from: o */
    public final Inflater f12597o;

    /* renamed from: p */
    public final C3599u f12598p;

    public C3478c(boolean z8) {
        this.f12595m = z8;
        C3588j c3588j = new C3588j();
        this.f12596n = c3588j;
        Inflater inflater = new Inflater(true);
        this.f12597o = inflater;
        this.f12598p = new C3599u(AbstractC3580b.m6625c(c3588j), inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12598p.close();
    }
}
