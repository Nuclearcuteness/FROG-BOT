package p136P7;

import java.security.MessageDigest;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p085J7.AbstractC1965l;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: P7.H */
/* loaded from: classes3.dex */
public final class C3572H extends C3591m {

    /* renamed from: q */
    public final transient byte[][] f12954q;

    /* renamed from: r */
    public final transient int[] f12955r;

    public C3572H(byte[][] bArr, int[] iArr) {
        super(C3591m.f12992p.f12993m);
        this.f12954q = bArr;
        this.f12955r = iArr;
    }

    @Override // p136P7.C3591m
    /* renamed from: a */
    public final String mo6591a() {
        return m6606u().mo6591a();
    }

    @Override // p136P7.C3591m
    /* renamed from: b */
    public final String mo6592b() {
        return m6606u().mo6592b();
    }

    @Override // p136P7.C3591m
    /* renamed from: d */
    public final C3591m mo6593d(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f12954q;
        int length = bArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int[] iArr = this.f12955r;
            int i10 = iArr[length + i8];
            int i11 = iArr[i8];
            messageDigest.update(bArr[i8], i10, i11 - i9);
            i8++;
            i9 = i11;
        }
        byte[] digest = messageDigest.digest();
        AbstractC5444k.m9025e(digest);
        return new C3591m(digest);
    }

    @Override // p136P7.C3591m
    /* renamed from: e */
    public final int mo6594e() {
        return this.f12955r[this.f12954q.length - 1];
    }

    @Override // p136P7.C3591m
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3591m) {
            C3591m c3591m = (C3591m) obj;
            if (c3591m.mo6594e() == mo6594e() && mo6601n(0, c3591m, mo6594e())) {
                return true;
            }
        }
        return false;
    }

    @Override // p136P7.C3591m
    /* renamed from: f */
    public final String mo6595f() {
        return m6606u().mo6595f();
    }

    @Override // p136P7.C3591m
    /* renamed from: g */
    public final int mo6596g(int i8, byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "other");
        return m6606u().mo6596g(i8, bArr);
    }

    @Override // p136P7.C3591m
    public final int hashCode() {
        int i8 = this.f12994n;
        if (i8 != 0) {
            return i8;
        }
        byte[][] bArr = this.f12954q;
        int length = bArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i9 < length) {
            int[] iArr = this.f12955r;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            byte[] bArr2 = bArr[i9];
            int i14 = (i13 - i10) + i12;
            while (i12 < i14) {
                i11 = (i11 * 31) + bArr2[i12];
                i12++;
            }
            i9++;
            i10 = i13;
        }
        this.f12994n = i11;
        return i11;
    }

    @Override // p136P7.C3591m
    /* renamed from: i */
    public final byte[] mo6597i() {
        return mo6604r();
    }

    @Override // p136P7.C3591m
    /* renamed from: j */
    public final byte mo6598j(int i8) {
        byte[][] bArr = this.f12954q;
        int length = bArr.length - 1;
        int[] iArr = this.f12955r;
        AbstractC3580b.m6627e(iArr[length], i8, 1L);
        int m4106H = AbstractC1965l.m4106H(this, i8);
        return bArr[m4106H][(i8 - (m4106H == 0 ? 0 : iArr[m4106H - 1])) + iArr[bArr.length + m4106H]];
    }

    @Override // p136P7.C3591m
    /* renamed from: k */
    public final int mo6599k(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "other");
        return m6606u().mo6599k(bArr);
    }

    @Override // p136P7.C3591m
    /* renamed from: m */
    public final boolean mo6600m(int i8, int i9, int i10, byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "other");
        if (i8 < 0 || i8 > mo6594e() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int i11 = i10 + i8;
        int m4106H = AbstractC1965l.m4106H(this, i8);
        while (i8 < i11) {
            int[] iArr = this.f12955r;
            int i12 = m4106H == 0 ? 0 : iArr[m4106H - 1];
            int i13 = iArr[m4106H] - i12;
            byte[][] bArr2 = this.f12954q;
            int i14 = iArr[bArr2.length + m4106H];
            int min = Math.min(i11, i13 + i12) - i8;
            if (!AbstractC3580b.m6623a((i8 - i12) + i14, i9, min, bArr2[m4106H], bArr)) {
                return false;
            }
            i9 += min;
            i8 += min;
            m4106H++;
        }
        return true;
    }

    @Override // p136P7.C3591m
    /* renamed from: n */
    public final boolean mo6601n(int i8, C3591m c3591m, int i9) {
        AbstractC5444k.m9028h(c3591m, "other");
        if (i8 >= 0 && i8 <= mo6594e() - i9) {
            int i10 = i9 + i8;
            int m4106H = AbstractC1965l.m4106H(this, i8);
            int i11 = 0;
            while (i8 < i10) {
                int[] iArr = this.f12955r;
                int i12 = m4106H == 0 ? 0 : iArr[m4106H - 1];
                int i13 = iArr[m4106H] - i12;
                byte[][] bArr = this.f12954q;
                int i14 = iArr[bArr.length + m4106H];
                int min = Math.min(i10, i13 + i12) - i8;
                if (c3591m.mo6600m(i11, (i8 - i12) + i14, min, bArr[m4106H])) {
                    i11 += min;
                    i8 += min;
                    m4106H++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p136P7.C3591m
    /* renamed from: o */
    public final C3591m mo6602o(int i8, int i9) {
        if (i9 == -1234567890) {
            i9 = mo6594e();
        }
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("beginIndex=", i8, " < 0").toString());
        }
        if (i9 > mo6594e()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("endIndex=", i9, " > length(");
            m16470x.append(mo6594e());
            m16470x.append(')');
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        int i10 = i9 - i8;
        if (i10 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i9, i8, "endIndex=", " < beginIndex=").toString());
        }
        if (i8 == 0 && i9 == mo6594e()) {
            return this;
        }
        if (i8 == i9) {
            return C3591m.f12992p;
        }
        int m4106H = AbstractC1965l.m4106H(this, i8);
        int m4106H2 = AbstractC1965l.m4106H(this, i9 - 1);
        byte[][] bArr = this.f12954q;
        byte[][] bArr2 = (byte[][]) AbstractC1145n.m2272f0(bArr, m4106H, m4106H2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f12955r;
        if (m4106H <= m4106H2) {
            int i11 = m4106H;
            int i12 = 0;
            while (true) {
                iArr[i12] = Math.min(iArr2[i11] - i8, i10);
                int i13 = i12 + 1;
                iArr[i12 + bArr2.length] = iArr2[bArr.length + i11];
                if (i11 == m4106H2) {
                    break;
                }
                i11++;
                i12 = i13;
            }
        }
        int i14 = m4106H != 0 ? iArr2[m4106H - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i8 - i14) + iArr[length];
        return new C3572H(bArr2, iArr);
    }

    @Override // p136P7.C3591m
    /* renamed from: q */
    public final C3591m mo6603q() {
        return m6606u().mo6603q();
    }

    @Override // p136P7.C3591m
    /* renamed from: r */
    public final byte[] mo6604r() {
        byte[] bArr = new byte[mo6594e()];
        byte[][] bArr2 = this.f12954q;
        int length = bArr2.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < length) {
            int[] iArr = this.f12955r;
            int i11 = iArr[length + i8];
            int i12 = iArr[i8];
            int i13 = i12 - i9;
            AbstractC1145n.m2264X(i10, i11, i11 + i13, bArr2[i8], bArr);
            i10 += i13;
            i8++;
            i9 = i12;
        }
        return bArr;
    }

    @Override // p136P7.C3591m
    /* renamed from: t */
    public final void mo6605t(C3588j c3588j, int i8) {
        AbstractC5444k.m9028h(c3588j, "buffer");
        int m4106H = AbstractC1965l.m4106H(this, 0);
        int i9 = 0;
        while (i9 < i8) {
            int[] iArr = this.f12955r;
            int i10 = m4106H == 0 ? 0 : iArr[m4106H - 1];
            int i11 = iArr[m4106H] - i10;
            byte[][] bArr = this.f12954q;
            int i12 = iArr[bArr.length + m4106H];
            int min = Math.min(i8, i11 + i10) - i9;
            int i13 = (i9 - i10) + i12;
            C3570F c3570f = new C3570F(bArr[m4106H], i13, i13 + min, true, false);
            C3570F c3570f2 = c3588j.f12990m;
            if (c3570f2 == null) {
                c3570f.f12950g = c3570f;
                c3570f.f12949f = c3570f;
                c3588j.f12990m = c3570f;
            } else {
                C3570F c3570f3 = c3570f2.f12950g;
                AbstractC5444k.m9025e(c3570f3);
                c3570f3.m6586b(c3570f);
            }
            i9 += min;
            m4106H++;
        }
        c3588j.f12991n += i8;
    }

    @Override // p136P7.C3591m
    public final String toString() {
        return m6606u().toString();
    }

    /* renamed from: u */
    public final C3591m m6606u() {
        return new C3591m(mo6604r());
    }
}
