package p068H7;

import java.util.ArrayList;
import java.util.Arrays;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1145n;
import p136P7.C3588j;
import p136P7.C3591m;
import p195W6.AbstractC5444k;

/* renamed from: H7.d */
/* loaded from: classes.dex */
public final class C1494d {

    /* renamed from: a */
    public final C3588j f5239a;

    /* renamed from: c */
    public boolean f5241c;

    /* renamed from: g */
    public int f5245g;

    /* renamed from: h */
    public int f5246h;

    /* renamed from: b */
    public int f5240b = Integer.MAX_VALUE;

    /* renamed from: d */
    public int f5242d = 4096;

    /* renamed from: e */
    public C1492b[] f5243e = new C1492b[8];

    /* renamed from: f */
    public int f5244f = 7;

    public C1494d(C3588j c3588j) {
        this.f5239a = c3588j;
    }

    /* renamed from: a */
    public final void m3208a(int i8) {
        int i9;
        if (i8 > 0) {
            int length = this.f5243e.length - 1;
            int i10 = 0;
            while (true) {
                i9 = this.f5244f;
                if (length < i9 || i8 <= 0) {
                    break;
                }
                C1492b c1492b = this.f5243e[length];
                AbstractC5444k.m9025e(c1492b);
                i8 -= c1492b.f5230c;
                int i11 = this.f5246h;
                C1492b c1492b2 = this.f5243e[length];
                AbstractC5444k.m9025e(c1492b2);
                this.f5246h = i11 - c1492b2.f5230c;
                this.f5245g--;
                i10++;
                length--;
            }
            C1492b[] c1492bArr = this.f5243e;
            int i12 = i9 + 1;
            System.arraycopy(c1492bArr, i12, c1492bArr, i12 + i10, this.f5245g);
            C1492b[] c1492bArr2 = this.f5243e;
            int i13 = this.f5244f + 1;
            Arrays.fill(c1492bArr2, i13, i13 + i10, (Object) null);
            this.f5244f += i10;
        }
    }

    /* renamed from: b */
    public final void m3209b(C1492b c1492b) {
        int i8 = this.f5242d;
        int i9 = c1492b.f5230c;
        if (i9 > i8) {
            C1492b[] c1492bArr = this.f5243e;
            AbstractC1145n.m2273g0(c1492bArr, null, 0, c1492bArr.length);
            this.f5244f = this.f5243e.length - 1;
            this.f5245g = 0;
            this.f5246h = 0;
            return;
        }
        m3208a((this.f5246h + i9) - i8);
        int i10 = this.f5245g + 1;
        C1492b[] c1492bArr2 = this.f5243e;
        if (i10 > c1492bArr2.length) {
            C1492b[] c1492bArr3 = new C1492b[c1492bArr2.length * 2];
            System.arraycopy(c1492bArr2, 0, c1492bArr3, c1492bArr2.length, c1492bArr2.length);
            this.f5244f = this.f5243e.length - 1;
            this.f5243e = c1492bArr3;
        }
        int i11 = this.f5244f;
        this.f5244f = i11 - 1;
        this.f5243e[i11] = c1492b;
        this.f5245g++;
        this.f5246h += i9;
    }

    /* renamed from: c */
    public final void m3210c(C3591m c3591m) {
        AbstractC5444k.m9028h(c3591m, "data");
        C3588j c3588j = this.f5239a;
        int[] iArr = AbstractC1487C.f5215a;
        int mo6594e = c3591m.mo6594e();
        long j8 = 0;
        for (int i8 = 0; i8 < mo6594e; i8++) {
            byte mo6598j = c3591m.mo6598j(i8);
            byte[] bArr = AbstractC0387c.f1313a;
            j8 += AbstractC1487C.f5216b[mo6598j & 255];
        }
        if (((int) ((j8 + 7) >> 3)) >= c3591m.mo6594e()) {
            m3212e(c3591m.mo6594e(), 127, 0);
            c3588j.m6654W(c3591m);
            return;
        }
        C3588j c3588j2 = new C3588j();
        int[] iArr2 = AbstractC1487C.f5215a;
        int mo6594e2 = c3591m.mo6594e();
        long j9 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < mo6594e2; i10++) {
            byte mo6598j2 = c3591m.mo6598j(i10);
            byte[] bArr2 = AbstractC0387c.f1313a;
            int i11 = mo6598j2 & 255;
            int i12 = AbstractC1487C.f5215a[i11];
            byte b8 = AbstractC1487C.f5216b[i11];
            j9 = (j9 << b8) | i12;
            i9 += b8;
            while (i9 >= 8) {
                i9 -= 8;
                c3588j2.m6657Z((int) (j9 >> i9));
            }
        }
        if (i9 > 0) {
            c3588j2.m6657Z((int) ((255 >>> i9) | (j9 << (8 - i9))));
        }
        C3591m m6641B = c3588j2.m6641B(c3588j2.f12991n);
        m3212e(m6641B.mo6594e(), 127, 128);
        c3588j.m6654W(m6641B);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3211d(ArrayList arrayList) {
        int i8;
        int i9;
        if (this.f5241c) {
            int i10 = this.f5240b;
            if (i10 < this.f5242d) {
                m3212e(i10, 31, 32);
            }
            this.f5241c = false;
            this.f5240b = Integer.MAX_VALUE;
            m3212e(this.f5242d, 31, 32);
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C1492b c1492b = (C1492b) arrayList.get(i11);
            C3591m mo6603q = c1492b.f5228a.mo6603q();
            Integer num = (Integer) AbstractC1495e.f5248b.get(mo6603q);
            C3591m c3591m = c1492b.f5229b;
            if (num != null) {
                int intValue = num.intValue();
                i9 = intValue + 1;
                if (2 <= i9 && i9 < 8) {
                    C1492b[] c1492bArr = AbstractC1495e.f5247a;
                    if (AbstractC5444k.m9023c(c1492bArr[intValue].f5229b, c3591m)) {
                        i8 = i9;
                    } else if (AbstractC5444k.m9023c(c1492bArr[i9].f5229b, c3591m)) {
                        i9 = intValue + 2;
                        i8 = i9;
                    }
                    if (i9 == -1) {
                        int i12 = this.f5244f + 1;
                        int length = this.f5243e.length;
                        while (true) {
                            if (i12 >= length) {
                                break;
                            }
                            C1492b c1492b2 = this.f5243e[i12];
                            AbstractC5444k.m9025e(c1492b2);
                            if (AbstractC5444k.m9023c(c1492b2.f5228a, mo6603q)) {
                                C1492b c1492b3 = this.f5243e[i12];
                                AbstractC5444k.m9025e(c1492b3);
                                if (AbstractC5444k.m9023c(c1492b3.f5229b, c3591m)) {
                                    i9 = AbstractC1495e.f5247a.length + (i12 - this.f5244f);
                                    break;
                                } else if (i8 == -1) {
                                    i8 = (i12 - this.f5244f) + AbstractC1495e.f5247a.length;
                                }
                            }
                            i12++;
                        }
                    }
                    if (i9 == -1) {
                        m3212e(i9, 127, 128);
                    } else if (i8 == -1) {
                        this.f5239a.m6657Z(64);
                        m3210c(mo6603q);
                        m3210c(c3591m);
                        m3209b(c1492b);
                    } else {
                        C3591m c3591m2 = C1492b.f5222d;
                        mo6603q.getClass();
                        AbstractC5444k.m9028h(c3591m2, "prefix");
                        if (!mo6603q.mo6601n(0, c3591m2, c3591m2.mo6594e()) || AbstractC5444k.m9023c(C1492b.f5227i, mo6603q)) {
                            m3212e(i8, 63, 64);
                            m3210c(c3591m);
                            m3209b(c1492b);
                        } else {
                            m3212e(i8, 15, 0);
                            m3210c(c3591m);
                        }
                    }
                }
                i8 = i9;
            } else {
                i8 = -1;
            }
            i9 = -1;
            if (i9 == -1) {
            }
            if (i9 == -1) {
            }
        }
    }

    /* renamed from: e */
    public final void m3212e(int i8, int i9, int i10) {
        C3588j c3588j = this.f5239a;
        if (i8 < i9) {
            c3588j.m6657Z(i8 | i10);
            return;
        }
        c3588j.m6657Z(i10 | i9);
        int i11 = i8 - i9;
        while (i11 >= 128) {
            c3588j.m6657Z(128 | (i11 & 127));
            i11 >>>= 7;
        }
        c3588j.m6657Z(i11);
    }
}
