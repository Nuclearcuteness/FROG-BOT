package p100L4;

import android.graphics.Typeface;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.C1134c;
import p119N6.C3208b;
import p136P7.AbstractC3579a;
import p136P7.AbstractC3580b;
import p136P7.C3565A;
import p136P7.C3581c;
import p136P7.C3584f;
import p136P7.C3588j;
import p136P7.C3591m;
import p144Q7.AbstractC3706b;
import p144Q7.AbstractC3707c;
import p144Q7.C3709e;
import p180V0.C4871t;
import p180V0.C4873v;
import p180V0.InterfaceC4875x;
import p195W6.AbstractC5444k;
import p225a2.C5896t;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7056w;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p359p0.AbstractC10510S;
import p359p0.C10505M;
import p359p0.C10508P;
import p359p0.C10512U;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;

/* renamed from: L4.A */
/* loaded from: classes.dex */
public final class C2792A implements InterfaceC4875x, InterfaceC5883g, InterfaceC10521b0 {

    /* renamed from: m */
    public final /* synthetic */ int f9853m;

    public /* synthetic */ C2792A(int i8) {
        this.f9853m = i8;
    }

    /* renamed from: a */
    public static final int m5099a(int i8) {
        return (i8 & 2) != 0 ? i8 | 64 : i8;
    }

    /* renamed from: b */
    public static final void m5100b(C3584f c3584f, long j8, boolean z8) {
        C3584f c3584f2;
        ReentrantLock reentrantLock = C3584f.f12974h;
        if (C3584f.f12978l == null) {
            C3584f.f12978l = new C3584f();
            C3581c c3581c = new C3581c("Okio Watchdog");
            c3581c.setDaemon(true);
            c3581c.start();
        }
        long nanoTime = System.nanoTime();
        if (j8 != 0 && z8) {
            c3584f.f12981g = Math.min(j8, c3584f.mo6613c() - nanoTime) + nanoTime;
        } else if (j8 != 0) {
            c3584f.f12981g = j8 + nanoTime;
        } else {
            if (!z8) {
                throw new AssertionError();
            }
            c3584f.f12981g = c3584f.mo6613c();
        }
        long j9 = c3584f.f12981g - nanoTime;
        C3584f c3584f3 = C3584f.f12978l;
        AbstractC5444k.m9025e(c3584f3);
        while (true) {
            c3584f2 = c3584f3.f12980f;
            if (c3584f2 == null || j9 < c3584f2.f12981g - nanoTime) {
                break;
            }
            AbstractC5444k.m9025e(c3584f2);
            c3584f3 = c3584f2;
        }
        c3584f.f12980f = c3584f2;
        c3584f3.f12980f = c3584f;
        if (c3584f3 == C3584f.f12978l) {
            C3584f.f12975i.signal();
        }
    }

    /* renamed from: c */
    public static final boolean m5101c(C3565A c3565a) {
        C3565A c3565a2 = C3709e.f13441e;
        c3565a.getClass();
        C3591m c3591m = AbstractC3707c.f13433a;
        C3591m c3591m2 = c3565a.f12930m;
        int m6676l = C3591m.m6676l(c3591m2, c3591m);
        if (m6676l == -1) {
            m6676l = C3591m.m6676l(c3591m2, AbstractC3707c.f13434b);
        }
        if (m6676l != -1) {
            c3591m2 = C3591m.m6677p(c3591m2, m6676l + 1, 0, 2);
        } else if (c3565a.m6555g() != null && c3591m2.mo6594e() == 2) {
            c3591m2 = C3591m.f12992p;
        }
        return !AbstractC7056w.m12383A0(c3591m2.m6679s(), ".class", true);
    }

    /* renamed from: f */
    public static final float m5102f(float f8, float[] fArr, float[] fArr2) {
        float f9;
        float f10;
        float f11;
        float abs = Math.abs(f8);
        float signum = Math.signum(f8);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            return signum * fArr2[binarySearch];
        }
        int i8 = -(binarySearch + 1);
        int i9 = i8 - 1;
        float f12 = 0.0f;
        if (i9 >= fArr.length - 1) {
            float f13 = fArr[fArr.length - 1];
            float f14 = fArr2[fArr.length - 1];
            if (f13 == 0.0f) {
                return 0.0f;
            }
            return (f14 / f13) * f8;
        }
        if (i9 == -1) {
            f9 = fArr[0];
            f10 = fArr2[0];
            f11 = 0.0f;
        } else {
            float f15 = fArr[i9];
            f9 = fArr[i8];
            f12 = fArr2[i9];
            f10 = fArr2[i8];
            f11 = f15;
        }
        return AbstractC6581D.m11790o(f12, f10, f11, f9, abs) * signum;
    }

    /* renamed from: g */
    public static C3584f m5103g() {
        C3584f c3584f = C3584f.f12978l;
        AbstractC5444k.m9025e(c3584f);
        C3584f c3584f2 = c3584f.f12980f;
        if (c3584f2 == null) {
            long nanoTime = System.nanoTime();
            C3584f.f12975i.await(C3584f.f12976j, TimeUnit.MILLISECONDS);
            C3584f c3584f3 = C3584f.f12978l;
            AbstractC5444k.m9025e(c3584f3);
            if (c3584f3.f12980f != null || System.nanoTime() - nanoTime < C3584f.f12977k) {
                return null;
            }
            return C3584f.f12978l;
        }
        long nanoTime2 = c3584f2.f12981g - System.nanoTime();
        if (nanoTime2 > 0) {
            C3584f.f12975i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C3584f c3584f4 = C3584f.f12978l;
        AbstractC5444k.m9025e(c3584f4);
        c3584f4.f12980f = c3584f2.f12980f;
        c3584f2.f12980f = null;
        c3584f2.f12979e = 2;
        return c3584f2;
    }

    /* renamed from: h */
    public static Typeface m5104h(String str, C4871t c4871t, int i8) {
        Typeface create;
        if (i8 == 0 && AbstractC5444k.m9023c(c4871t, C4871t.f19472s) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        create = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c4871t.f19477m, i8 == 1);
        return create;
    }

    /* renamed from: j */
    public static C3591m m5105j(String str) {
        char c6;
        int i8;
        char charAt;
        char c8 = 'A';
        AbstractC5444k.m9028h(str, "<this>");
        byte[] bArr = AbstractC3579a.f12965a;
        int length = str.length();
        while (true) {
            c6 = '\t';
            if (length <= 0 || !((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
                break;
            }
            length--;
        }
        int i9 = (int) ((length * 6) / 8);
        byte[] bArr2 = new byte[i9];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i10 < length) {
                char charAt2 = str.charAt(i10);
                if (c8 <= charAt2 && charAt2 < '[') {
                    i8 = charAt2 - 'A';
                } else if ('a' <= charAt2 && charAt2 < '{') {
                    i8 = charAt2 - 'G';
                } else if ('0' <= charAt2 && charAt2 < ':') {
                    i8 = charAt2 + 4;
                } else if (charAt2 == '+' || charAt2 == '-') {
                    i8 = 62;
                } else if (charAt2 == '/' || charAt2 == '_') {
                    i8 = 63;
                } else {
                    if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != c6) {
                        break;
                    }
                    i10++;
                    c8 = 'A';
                    c6 = '\t';
                }
                int i14 = i8 | (i12 << 6);
                i11++;
                if (i11 % 4 == 0) {
                    bArr2[i13] = (byte) (i14 >> 16);
                    int i15 = i13 + 2;
                    bArr2[i13 + 1] = (byte) (i14 >> 8);
                    i13 += 3;
                    bArr2[i15] = (byte) i14;
                }
                i12 = i14;
                i10++;
                c8 = 'A';
                c6 = '\t';
            } else {
                int i16 = i11 % 4;
                if (i16 != 1) {
                    if (i16 == 2) {
                        bArr2[i13] = (byte) ((i12 << 12) >> 16);
                        i13 = 1 + i13;
                    } else if (i16 == 3) {
                        int i17 = i12 << 6;
                        int i18 = 1 + i13;
                        bArr2[i13] = (byte) (i17 >> 16);
                        i13 += 2;
                        bArr2[i18] = (byte) (i17 >> 8);
                    }
                    if (i13 != i9) {
                        bArr2 = Arrays.copyOf(bArr2, i13);
                        AbstractC5444k.m9027g(bArr2, "copyOf(...)");
                    }
                }
            }
        }
        bArr2 = null;
        if (bArr2 != null) {
            return new C3591m(bArr2);
        }
        return null;
    }

    /* renamed from: k */
    public static C3591m m5106k(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 * 2;
            bArr[i8] = (byte) (AbstractC3706b.m6872a(str.charAt(i9 + 1)) + (AbstractC3706b.m6872a(str.charAt(i9)) << 4));
        }
        return new C3591m(bArr);
    }

    /* renamed from: l */
    public static C3591m m5107l(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        C3591m c3591m = new C3591m(bytes);
        c3591m.f12995o = str;
        return c3591m;
    }

    /* renamed from: n */
    public static EnumC2798C m5108n(String str) {
        Object obj;
        C3208b c3208b = EnumC2798C.f9884w;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2798C) obj).f9885m.equals(str)) {
                break;
            }
        }
        EnumC2798C enumC2798C = (EnumC2798C) obj;
        return enumC2798C == null ? EnumC2798C.f9878q : enumC2798C;
    }

    /* renamed from: o */
    public static EnumC2801D m5109o(String str) {
        Object obj;
        C3208b c3208b = EnumC2801D.f9896s;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2801D) obj).f9897m.equals(str)) {
                break;
            }
        }
        EnumC2801D enumC2801D = (EnumC2801D) obj;
        return enumC2801D == null ? EnumC2801D.f9893p : enumC2801D;
    }

    /* renamed from: p */
    public static EnumC2892f2 m5110p(String str) {
        Object obj;
        C3208b c3208b = EnumC2892f2.f10393E;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj = null;
                break;
            }
            obj = m16464r.next();
            if (((EnumC2892f2) obj).f10405m.equals(str)) {
                break;
            }
        }
        EnumC2892f2 enumC2892f2 = (EnumC2892f2) obj;
        return enumC2892f2 == null ? EnumC2892f2.f10395q : enumC2892f2;
    }

    /* renamed from: q */
    public static C3565A m5111q(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        C3591m c3591m = AbstractC3707c.f13433a;
        C3588j c3588j = new C3588j();
        c3588j.m6666f0(str);
        return AbstractC3707c.m6876d(c3588j, false);
    }

    /* renamed from: r */
    public static C3565A m5112r(File file) {
        String str = C3565A.f12929n;
        String file2 = file.toString();
        AbstractC5444k.m9027g(file2, "toString(...)");
        return m5111q(file2);
    }

    /* renamed from: s */
    public static C10505M m5113s(List list) {
        return new C10505M(list, null, AbstractC10102f.m16042I(0.0f, 0.0f), AbstractC10102f.m16042I(Float.POSITIVE_INFINITY, 0.0f));
    }

    /* renamed from: t */
    public static C10505M m5114t(C0911j[] c0911jArr, float f8, float f9, int i8) {
        if ((i8 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i8 & 4) != 0) {
            f9 = Float.POSITIVE_INFINITY;
        }
        return m5115u((C0911j[]) Arrays.copyOf(c0911jArr, c0911jArr.length), AbstractC10102f.m16042I(f8, 0.0f), AbstractC10102f.m16042I(f9, 0.0f));
    }

    /* renamed from: u */
    public static C10505M m5115u(C0911j[] c0911jArr, long j8, long j9) {
        ArrayList arrayList = new ArrayList(c0911jArr.length);
        for (C0911j c0911j : c0911jArr) {
            arrayList.add(new C10548x(((C10548x) c0911j.f3269n).f44723a));
        }
        ArrayList arrayList2 = new ArrayList(c0911jArr.length);
        for (C0911j c0911j2 : c0911jArr) {
            arrayList2.add(Float.valueOf(((Number) c0911j2.f3268m).floatValue()));
        }
        return new C10505M(arrayList, arrayList2, j8, j9);
    }

    /* renamed from: v */
    public static C3591m m5116v(byte[] bArr) {
        C3591m c3591m = C3591m.f12992p;
        AbstractC5444k.m9028h(bArr, "<this>");
        int length = bArr.length;
        AbstractC3580b.m6627e(bArr.length, 0, length);
        return new C3591m(AbstractC1145n.m2271e0(bArr, 0, length));
    }

    /* renamed from: w */
    public static C10512U m5117w(List list, long j8, float f8, int i8) {
        if ((i8 & 2) != 0) {
            j8 = 9205357640488583168L;
        }
        return new C10512U(list, null, j8, (i8 & 4) != 0 ? Float.POSITIVE_INFINITY : f8);
    }

    /* renamed from: y */
    public static C10505M m5118y(List list, float f8, float f9, int i8) {
        if ((i8 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i8 & 4) != 0) {
            f9 = Float.POSITIVE_INFINITY;
        }
        return new C10505M(list, null, AbstractC10102f.m16042I(0.0f, f8), AbstractC10102f.m16042I(0.0f, f9));
    }

    /* renamed from: z */
    public static C10505M m5119z(C0911j[] c0911jArr, float f8, float f9, int i8) {
        if ((i8 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i8 & 4) != 0) {
            f9 = Float.POSITIVE_INFINITY;
        }
        return m5115u((C0911j[]) Arrays.copyOf(c0911jArr, c0911jArr.length), AbstractC10102f.m16042I(0.0f, f8), AbstractC10102f.m16042I(0.0f, f9));
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    public InterfaceC5884h mo254d() {
        return new C5896t();
    }

    @Override // p180V0.InterfaceC4875x
    /* renamed from: e */
    public Typeface mo5120e(C4873v c4873v, C4871t c4871t, int i8) {
        return m5104h(c4873v.f19479p, c4871t, i8);
    }

    @Override // p180V0.InterfaceC4875x
    /* renamed from: m */
    public Typeface mo5121m(int i8, C4871t c4871t) {
        return m5104h(null, c4871t, i8);
    }

    public String toString() {
        switch (this.f9853m) {
            case 25:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    @Override // p359p0.InterfaceC10521b0
    /* renamed from: x */
    public AbstractC10510S mo1084x(long j8, EnumC6458m enumC6458m, InterfaceC6447b interfaceC6447b) {
        return new C10508P(AbstractC10108l.m16111N(0L, j8));
    }
}
