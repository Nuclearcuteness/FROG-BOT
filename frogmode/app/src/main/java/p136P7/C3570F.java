package p136P7;

import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;

/* renamed from: P7.F */
/* loaded from: classes.dex */
public final class C3570F {

    /* renamed from: a */
    public final byte[] f12944a;

    /* renamed from: b */
    public int f12945b;

    /* renamed from: c */
    public int f12946c;

    /* renamed from: d */
    public boolean f12947d;

    /* renamed from: e */
    public final boolean f12948e;

    /* renamed from: f */
    public C3570F f12949f;

    /* renamed from: g */
    public C3570F f12950g;

    public C3570F() {
        this.f12944a = new byte[8192];
        this.f12948e = true;
        this.f12947d = false;
    }

    /* renamed from: a */
    public final C3570F m6585a() {
        C3570F c3570f = this.f12949f;
        if (c3570f == this) {
            c3570f = null;
        }
        C3570F c3570f2 = this.f12950g;
        AbstractC5444k.m9025e(c3570f2);
        c3570f2.f12949f = this.f12949f;
        C3570F c3570f3 = this.f12949f;
        AbstractC5444k.m9025e(c3570f3);
        c3570f3.f12950g = this.f12950g;
        this.f12949f = null;
        this.f12950g = null;
        return c3570f;
    }

    /* renamed from: b */
    public final void m6586b(C3570F c3570f) {
        AbstractC5444k.m9028h(c3570f, "segment");
        c3570f.f12950g = this;
        c3570f.f12949f = this.f12949f;
        C3570F c3570f2 = this.f12949f;
        AbstractC5444k.m9025e(c3570f2);
        c3570f2.f12950g = c3570f;
        this.f12949f = c3570f;
    }

    /* renamed from: c */
    public final C3570F m6587c() {
        this.f12947d = true;
        return new C3570F(this.f12944a, this.f12945b, this.f12946c, true, false);
    }

    /* renamed from: d */
    public final void m6588d(C3570F c3570f, int i8) {
        AbstractC5444k.m9028h(c3570f, "sink");
        if (!c3570f.f12948e) {
            throw new IllegalStateException("only owner can write");
        }
        int i9 = c3570f.f12946c;
        int i10 = i9 + i8;
        if (i10 > 8192) {
            if (c3570f.f12947d) {
                throw new IllegalArgumentException();
            }
            int i11 = c3570f.f12945b;
            if (i10 - i11 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c3570f.f12944a;
            AbstractC1145n.m2270d0(bArr, bArr, 0, i11, i9, 2);
            c3570f.f12946c -= c3570f.f12945b;
            c3570f.f12945b = 0;
        }
        int i12 = c3570f.f12946c;
        int i13 = this.f12945b;
        AbstractC1145n.m2264X(i12, i13, i13 + i8, this.f12944a, c3570f.f12944a);
        c3570f.f12946c += i8;
        this.f12945b += i8;
    }

    public C3570F(byte[] bArr, int i8, int i9, boolean z8, boolean z9) {
        AbstractC5444k.m9028h(bArr, "data");
        this.f12944a = bArr;
        this.f12945b = i8;
        this.f12946c = i9;
        this.f12947d = z8;
        this.f12948e = z9;
    }
}
