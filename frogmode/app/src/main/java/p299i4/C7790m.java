package p299i4;

import p129P.AbstractC3489c;
import p136P7.AbstractC3580b;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p136P7.C3569E;
import p136P7.InterfaceC3590l;
import p310j4.C8937g;
import p412v4.AbstractC11539e;

/* renamed from: i4.m */
/* loaded from: classes.dex */
public final class C7790m extends AbstractC7791n {

    /* renamed from: m */
    public final C3565A f31915m;

    /* renamed from: n */
    public final AbstractC3594p f31916n;

    /* renamed from: o */
    public final String f31917o;

    /* renamed from: p */
    public final C8937g f31918p;

    /* renamed from: q */
    public boolean f31919q;

    /* renamed from: r */
    public C3569E f31920r;

    public C7790m(C3565A c3565a, AbstractC3594p abstractC3594p, String str, C8937g c8937g) {
        this.f31915m = c3565a;
        this.f31916n = abstractC3594p;
        this.f31917o = str;
        this.f31918p = c8937g;
    }

    @Override // p299i4.AbstractC7791n
    /* renamed from: b */
    public final AbstractC3489c mo13449b() {
        return null;
    }

    @Override // p299i4.AbstractC7791n
    /* renamed from: c */
    public final synchronized InterfaceC3590l mo13450c() {
        if (this.f31919q) {
            throw new IllegalStateException("closed");
        }
        C3569E c3569e = this.f31920r;
        if (c3569e != null) {
            return c3569e;
        }
        C3569E m6625c = AbstractC3580b.m6625c(this.f31916n.mo6621i(this.f31915m));
        this.f31920r = m6625c;
        return m6625c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f31919q = true;
            C3569E c3569e = this.f31920r;
            if (c3569e != null) {
                AbstractC11539e.m18813a(c3569e);
            }
            C8937g c8937g = this.f31918p;
            if (c8937g != null) {
                AbstractC11539e.m18813a(c8937g);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
