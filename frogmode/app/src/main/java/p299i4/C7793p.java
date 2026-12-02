package p299i4;

import p129P.AbstractC3489c;
import p136P7.AbstractC3594p;
import p136P7.C3601w;
import p136P7.InterfaceC3590l;
import p195W6.AbstractC5444k;
import p412v4.AbstractC11539e;

/* renamed from: i4.p */
/* loaded from: classes.dex */
public final class C7793p extends AbstractC7791n {

    /* renamed from: m */
    public final AbstractC3489c f31922m;

    /* renamed from: n */
    public boolean f31923n;

    /* renamed from: o */
    public final InterfaceC3590l f31924o;

    public C7793p(InterfaceC3590l interfaceC3590l, AbstractC3489c abstractC3489c) {
        this.f31922m = abstractC3489c;
        this.f31924o = interfaceC3590l;
    }

    @Override // p299i4.AbstractC7791n
    /* renamed from: b */
    public final AbstractC3489c mo13449b() {
        return this.f31922m;
    }

    @Override // p299i4.AbstractC7791n
    /* renamed from: c */
    public final synchronized InterfaceC3590l mo13450c() {
        InterfaceC3590l interfaceC3590l;
        try {
            if (this.f31923n) {
                throw new IllegalStateException("closed");
            }
            interfaceC3590l = this.f31924o;
            if (interfaceC3590l == null) {
                C3601w c3601w = AbstractC3594p.f13007a;
                AbstractC5444k.m9025e(null);
                c3601w.mo6621i(null);
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC3590l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f31923n = true;
        InterfaceC3590l interfaceC3590l = this.f31924o;
        if (interfaceC3590l != null) {
            AbstractC11539e.m18813a(interfaceC3590l);
        }
    }
}
