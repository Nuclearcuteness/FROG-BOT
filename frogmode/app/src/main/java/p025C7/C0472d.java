package p025C7;

import p136P7.AbstractC3596r;
import p136P7.C3583e;

/* renamed from: C7.d */
/* loaded from: classes3.dex */
public final class C0472d extends AbstractC3596r {

    /* renamed from: n */
    public boolean f1653n;

    /* renamed from: o */
    public final /* synthetic */ C0476h f1654o;

    /* renamed from: p */
    public final /* synthetic */ C0473e f1655p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0472d(C3583e c3583e, C0476h c0476h, C0473e c0473e) {
        super(c3583e);
        this.f1654o = c0476h;
        this.f1655p = c0473e;
    }

    @Override // p136P7.AbstractC3596r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.f1653n) {
            return;
        }
        this.f1653n = true;
        C0476h c0476h = this.f1654o;
        C0473e c0473e = this.f1655p;
        synchronized (c0476h) {
            int i8 = c0473e.f1663h - 1;
            c0473e.f1663h = i8;
            if (i8 == 0 && c0473e.f1661f) {
                c0476h.m1196B(c0473e);
            }
        }
    }
}
