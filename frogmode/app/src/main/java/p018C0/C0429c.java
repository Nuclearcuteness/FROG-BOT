package p018C0;

import p026D.C0479B;
import p026D.C0482E;
import p026D.C0483F;
import p026D.C0498f;
import p026D.C0512t;
import p026D.C0517y;
import p026D.C0518z;
import p041E6.C0907f;
import p129P.AbstractC3489c;
import p169T7.AbstractC4587d;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6453h;
import p407v.AbstractC11375i;

/* renamed from: C0.c */
/* loaded from: classes3.dex */
public final class C0429c {

    /* renamed from: a */
    public final int f1524a;

    /* renamed from: b */
    public int f1525b;

    /* renamed from: c */
    public final Object f1526c;

    /* renamed from: d */
    public final Object f1527d;

    /* renamed from: e */
    public final Object f1528e;

    /* renamed from: f */
    public final Object f1529f;

    public C0429c(C0479B c0479b, int i8, int i9, C0512t c0512t, C0483F c0483f) {
        this.f1529f = c0479b;
        this.f1526c = c0479b;
        this.f1524a = i8;
        this.f1525b = i9;
        this.f1527d = c0512t;
        this.f1528e = c0483f;
    }

    /* renamed from: a */
    public void m1024a(float f8, long j8) {
        int i8 = (this.f1525b + 1) % 20;
        this.f1525b = i8;
        C0427a[] c0427aArr = (C0427a[]) this.f1526c;
        C0427a c0427a = c0427aArr[i8];
        if (c0427a != null) {
            c0427a.f1520a = j8;
            c0427a.f1521b = f8;
        } else {
            C0427a c0427a2 = new C0427a();
            c0427a2.f1520a = j8;
            c0427a2.f1521b = f8;
            c0427aArr[i8] = c0427a2;
        }
    }

    /* renamed from: b */
    public float m1025b(float f8) {
        float[] fArr;
        float[] fArr2;
        float f9;
        float f10;
        float f11 = f8;
        float f12 = 0.0f;
        if (f11 <= 0.0f) {
            AbstractC5779a.m9577U("maximumVelocity should be a positive value. You specified=" + f11);
            throw null;
        }
        int i8 = this.f1525b;
        C0427a[] c0427aArr = (C0427a[]) this.f1526c;
        C0427a c0427a = c0427aArr[i8];
        if (c0427a == null) {
            f9 = 0.0f;
        } else {
            int i9 = 0;
            C0427a c0427a2 = c0427a;
            while (true) {
                C0427a c0427a3 = c0427aArr[i8];
                fArr = (float[]) this.f1527d;
                fArr2 = (float[]) this.f1528e;
                if (c0427a3 != null) {
                    long j8 = c0427a.f1520a;
                    long j9 = c0427a3.f1520a;
                    float f13 = j8 - j9;
                    int i10 = i8;
                    f9 = 0.0f;
                    float abs = Math.abs(j9 - c0427a2.f1520a);
                    if (f13 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    fArr[i9] = c0427a3.f1521b;
                    fArr2[i9] = -f13;
                    i8 = (i10 == 0 ? 20 : i10) - 1;
                    i9++;
                    if (i9 >= 20) {
                        break;
                    }
                    c0427a2 = c0427a3;
                } else {
                    f9 = 0.0f;
                    break;
                }
            }
            if (i9 >= this.f1524a) {
                int m18602c = AbstractC11375i.m18602c(1);
                if (m18602c == 0) {
                    try {
                        float[] fArr3 = (float[]) this.f1529f;
                        AbstractC4587d.m7634L(fArr2, fArr, i9, fArr3);
                        f10 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f10 = 0.0f;
                    }
                } else {
                    if (m18602c != 1) {
                        throw new C0907f();
                    }
                    int i11 = i9 - 1;
                    float f14 = fArr2[i11];
                    int i12 = i11;
                    float f15 = 0.0f;
                    while (i12 > 0) {
                        int i13 = i12 - 1;
                        float f16 = fArr2[i13];
                        if (f14 != f16) {
                            float f17 = (fArr[i12] - fArr[i13]) / (f14 - f16);
                            f15 += Math.abs(f17) * (f17 - (Math.signum(f15) * ((float) Math.sqrt(Math.abs(f15) * 2))));
                            if (i12 == i11) {
                                f15 *= 0.5f;
                            }
                        }
                        i12--;
                        f14 = f16;
                    }
                    f10 = Math.signum(f15) * ((float) Math.sqrt(Math.abs(f15) * 2));
                }
                f12 = f10 * 1000;
            } else {
                f12 = 0.0f;
            }
        }
        if (f12 == f9 || Float.isNaN(f12)) {
            return 0.0f;
        }
        if (f12 <= f9) {
            f11 = -f11;
            if (f12 >= f11) {
                return f12;
            }
        } else if (f12 <= f11) {
            f11 = f12;
        }
        return f11;
    }

    /* renamed from: c */
    public long m1026c(int i8, int i9) {
        int i10;
        C0479B c0479b = (C0479B) this.f1526c;
        int[] iArr = c0479b.f1703a;
        if (i9 == 1) {
            i10 = iArr[i8];
        } else {
            int i11 = (i9 + i8) - 1;
            int[] iArr2 = c0479b.f1704b;
            i10 = (iArr2[i11] + iArr[i11]) - iArr2[i8];
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 >= 0) {
            return AbstractC3489c.m6434N(i10, i10, 0, Integer.MAX_VALUE);
        }
        AbstractC6453h.m11077F("width(" + i10 + ") must be >= 0");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: d */
    public C0518z m1027d(int i8) {
        C0482E m1255b = ((C0483F) this.f1528e).m1255b(i8);
        ?? r52 = m1255b.f1711o;
        int size = r52.size();
        int i9 = m1255b.f1710n;
        int i10 = (size == 0 || i9 + size == this.f1524a) ? 0 : this.f1525b;
        C0517y[] c0517yArr = new C0517y[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = (int) ((C0498f) r52.get(i12)).f1761a;
            int i14 = i10;
            C0517y m1270b = ((C0512t) this.f1527d).m1270b(i9 + i12, m1026c(i11, i13), i11, i13, i14);
            i10 = i14;
            i11 += i13;
            c0517yArr[i12] = m1270b;
        }
        return new C0518z(i8, c0517yArr, (C0479B) this.f1529f, r52, i10);
    }

    public C0429c() {
        int i8;
        int m18602c = AbstractC11375i.m18602c(1);
        if (m18602c == 0) {
            i8 = 3;
        } else {
            if (m18602c != 1) {
                throw new C0907f();
            }
            i8 = 2;
        }
        this.f1524a = i8;
        this.f1526c = new C0427a[20];
        this.f1527d = new float[20];
        this.f1528e = new float[20];
        this.f1529f = new float[3];
    }
}
