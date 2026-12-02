package p136P7;

import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.B */
/* loaded from: classes.dex */
public final class C3566B implements InterfaceC3575K, AutoCloseable {

    /* renamed from: m */
    public final InterfaceC3590l f12931m;

    /* renamed from: n */
    public final C3588j f12932n;

    /* renamed from: o */
    public C3570F f12933o;

    /* renamed from: p */
    public int f12934p;

    /* renamed from: q */
    public boolean f12935q;

    /* renamed from: r */
    public long f12936r;

    public C3566B(InterfaceC3590l interfaceC3590l) {
        this.f12931m = interfaceC3590l;
        C3588j mo6580r = interfaceC3590l.mo6580r();
        this.f12932n = mo6580r;
        C3570F c3570f = mo6580r.f12990m;
        this.f12933o = c3570f;
        this.f12934p = c3570f != null ? c3570f.f12945b : -1;
    }

    @Override // p136P7.InterfaceC3575K
    /* renamed from: a */
    public final C3577M mo1176a() {
        return this.f12931m.mo1176a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12935q = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r3 == r5.f12945b) goto L15;
     */
    @Override // p136P7.InterfaceC3575K
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo1177d(C3588j c3588j, long j8) {
        C3570F c3570f;
        AbstractC5444k.m9028h(c3588j, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "byteCount < 0: ").toString());
        }
        if (this.f12935q) {
            throw new IllegalStateException("closed");
        }
        C3570F c3570f2 = this.f12933o;
        C3588j c3588j2 = this.f12932n;
        if (c3570f2 != null) {
            C3570F c3570f3 = c3588j2.f12990m;
            if (c3570f2 == c3570f3) {
                int i8 = this.f12934p;
                AbstractC5444k.m9025e(c3570f3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j8 == 0) {
            return 0L;
        }
        if (!this.f12931m.mo6574j(this.f12936r + 1)) {
            return -1L;
        }
        if (this.f12933o == null && (c3570f = c3588j2.f12990m) != null) {
            this.f12933o = c3570f;
            this.f12934p = c3570f.f12945b;
        }
        long min = Math.min(j8, c3588j2.f12991n - this.f12936r);
        this.f12932n.m6664e(c3588j, this.f12936r, min);
        this.f12936r += min;
        return min;
    }
}
