package p011B2;

import java.util.NoSuchElementException;

/* renamed from: B2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC0318b implements InterfaceC0329m {

    /* renamed from: m */
    public final long f1012m;

    /* renamed from: n */
    public final long f1013n;

    /* renamed from: o */
    public long f1014o;

    public AbstractC0318b(long j8, long j9) {
        this.f1012m = j8;
        this.f1013n = j9;
        this.f1014o = j8 - 1;
    }

    /* renamed from: b */
    public final void m806b() {
        long j8 = this.f1014o;
        if (j8 < this.f1012m || j8 > this.f1013n) {
            throw new NoSuchElementException();
        }
    }

    @Override // p011B2.InterfaceC0329m
    public final boolean next() {
        long j8 = this.f1014o + 1;
        this.f1014o = j8;
        return !(j8 > this.f1013n);
    }
}
