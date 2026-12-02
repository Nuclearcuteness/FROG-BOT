package p189W0;

import java.util.NoSuchElementException;
import p008B.AbstractC0203L;
import p064H2.C1426f;
import p112N.C3139m;
import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p194W5.AbstractC5427e;
import p199X1.C5642y;
import p208Y1.C5723d;
import p246c3.InterfaceC6472b;
import p349o.AbstractC10303E;

/* renamed from: W0.k */
/* loaded from: classes3.dex */
public final class C5197k implements InterfaceC6472b {

    /* renamed from: a */
    public final /* synthetic */ int f20933a;

    /* renamed from: b */
    public int f20934b;

    /* renamed from: c */
    public int f20935c;

    /* renamed from: d */
    public int f20936d;

    /* renamed from: e */
    public int f20937e;

    /* renamed from: f */
    public Object f20938f;

    public C5197k(C3625f c3625f, long j8) {
        this.f20933a = 0;
        String str = c3625f.f13147m;
        C1426f c1426f = new C1426f(3, (byte) 0);
        c1426f.f4957d = str;
        c1426f.f4955b = -1;
        c1426f.f4956c = -1;
        this.f20938f = c1426f;
        this.f20934b = C3616L.m6720e(j8);
        this.f20935c = C3616L.m6719d(j8);
        this.f20936d = -1;
        this.f20937e = -1;
        int m6720e = C3616L.m6720e(j8);
        int m6719d = C3616L.m6719d(j8);
        String str2 = c3625f.f13147m;
        if (m6720e < 0 || m6720e > str2.length()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("start (", m6720e, ") offset is outside of text region ");
            m16470x.append(str2.length());
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        if (m6719d < 0 || m6719d > str2.length()) {
            StringBuilder m16470x2 = AbstractC10303E.m16470x("end (", m6719d, ") offset is outside of text region ");
            m16470x2.append(str2.length());
            throw new IndexOutOfBoundsException(m16470x2.toString());
        }
        if (m6720e > m6719d) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(m6720e, m6719d, "Do not set reversed range: ", " > "));
        }
    }

    @Override // p246c3.InterfaceC6472b
    /* renamed from: a */
    public int mo3882a() {
        return -1;
    }

    @Override // p246c3.InterfaceC6472b
    /* renamed from: b */
    public int mo3883b() {
        return this.f20934b;
    }

    @Override // p246c3.InterfaceC6472b
    /* renamed from: c */
    public int mo3884c() {
        C5642y c5642y = (C5642y) this.f20938f;
        int i8 = this.f20935c;
        if (i8 == 8) {
            return c5642y.m9396B();
        }
        if (i8 == 16) {
            return c5642y.m9402H();
        }
        int i9 = this.f20936d;
        this.f20936d = i9 + 1;
        if (i9 % 2 != 0) {
            return this.f20937e & 15;
        }
        int m9396B = c5642y.m9396B();
        this.f20937e = m9396B;
        return (m9396B & 240) >> 4;
    }

    /* renamed from: d */
    public void m8676d(long j8) {
        int i8 = this.f20936d;
        long[] jArr = (long[]) this.f20938f;
        if (i8 == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i9 = this.f20934b;
            int i10 = length2 - i9;
            System.arraycopy(jArr, i9, jArr2, 0, i10);
            System.arraycopy((long[]) this.f20938f, 0, jArr2, i10, i9);
            this.f20934b = 0;
            this.f20935c = this.f20936d - 1;
            this.f20938f = jArr2;
            this.f20937e = length - 1;
        }
        int i11 = (this.f20935c + 1) & this.f20937e;
        this.f20935c = i11;
        ((long[]) this.f20938f)[i11] = j8;
        this.f20936d++;
    }

    /* renamed from: e */
    public void m8677e(int i8, int i9) {
        long m6471m = AbstractC3489c.m6471m(i8, i9);
        ((C1426f) this.f20938f).m3127t(i8, i9, "");
        long m8909V = AbstractC5427e.m8909V(AbstractC3489c.m6471m(this.f20934b, this.f20935c), m6471m);
        m8686n(C3616L.m6720e(m8909V));
        m8685m(C3616L.m6719d(m8909V));
        int i10 = this.f20936d;
        if (i10 != -1) {
            long m8909V2 = AbstractC5427e.m8909V(AbstractC3489c.m6471m(i10, this.f20937e), m6471m);
            if (C3616L.m6717b(m8909V2)) {
                this.f20936d = -1;
                this.f20937e = -1;
            } else {
                this.f20936d = C3616L.m6720e(m8909V2);
                this.f20937e = C3616L.m6719d(m8909V2);
            }
        }
    }

    /* renamed from: f */
    public long m8678f() {
        if (this.f20936d != 0) {
            return ((long[]) this.f20938f)[this.f20934b];
        }
        throw new NoSuchElementException();
    }

    /* renamed from: g */
    public char m8679g(int i8) {
        C1426f c1426f = (C1426f) this.f20938f;
        C3139m c3139m = (C3139m) c1426f.f4958e;
        if (c3139m == null) {
            return ((String) c1426f.f4957d).charAt(i8);
        }
        if (i8 < c1426f.f4955b) {
            return ((String) c1426f.f4957d).charAt(i8);
        }
        int m5532d = c3139m.f11241b - c3139m.m5532d();
        int i9 = c1426f.f4955b;
        if (i8 >= m5532d + i9) {
            return ((String) c1426f.f4957d).charAt(i8 - ((m5532d - c1426f.f4956c) + i9));
        }
        int i10 = i8 - i9;
        int i11 = c3139m.f11242c;
        return i10 < i11 ? ((char[]) c3139m.f11244e)[i10] : ((char[]) c3139m.f11244e)[(i10 - i11) + c3139m.f11243d];
    }

    /* renamed from: h */
    public C3616L m8680h() {
        int i8 = this.f20936d;
        if (i8 != -1) {
            return new C3616L(AbstractC3489c.m6471m(i8, this.f20937e));
        }
        return null;
    }

    /* renamed from: i */
    public long m8681i() {
        int i8 = this.f20936d;
        if (i8 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.f20938f;
        int i9 = this.f20934b;
        long j8 = jArr[i9];
        this.f20934b = this.f20937e & (i9 + 1);
        this.f20936d = i8 - 1;
        return j8;
    }

    /* renamed from: j */
    public void m8682j(int i8, int i9, String str) {
        C1426f c1426f = (C1426f) this.f20938f;
        if (i8 < 0 || i8 > c1426f.m3116i()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("start (", i8, ") offset is outside of text region ");
            m16470x.append(c1426f.m3116i());
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        if (i9 < 0 || i9 > c1426f.m3116i()) {
            StringBuilder m16470x2 = AbstractC10303E.m16470x("end (", i9, ") offset is outside of text region ");
            m16470x2.append(c1426f.m3116i());
            throw new IndexOutOfBoundsException(m16470x2.toString());
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "Do not set reversed range: ", " > "));
        }
        c1426f.m3127t(i8, i9, str);
        m8686n(str.length() + i8);
        m8685m(str.length() + i8);
        this.f20936d = -1;
        this.f20937e = -1;
    }

    /* renamed from: k */
    public void m8683k(int i8, int i9) {
        C1426f c1426f = (C1426f) this.f20938f;
        if (i8 < 0 || i8 > c1426f.m3116i()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("start (", i8, ") offset is outside of text region ");
            m16470x.append(c1426f.m3116i());
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        if (i9 < 0 || i9 > c1426f.m3116i()) {
            StringBuilder m16470x2 = AbstractC10303E.m16470x("end (", i9, ") offset is outside of text region ");
            m16470x2.append(c1426f.m3116i());
            throw new IndexOutOfBoundsException(m16470x2.toString());
        }
        if (i8 >= i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "Do not set reversed or empty range: ", " > "));
        }
        this.f20936d = i8;
        this.f20937e = i9;
    }

    /* renamed from: l */
    public void m8684l(int i8, int i9) {
        C1426f c1426f = (C1426f) this.f20938f;
        if (i8 < 0 || i8 > c1426f.m3116i()) {
            StringBuilder m16470x = AbstractC10303E.m16470x("start (", i8, ") offset is outside of text region ");
            m16470x.append(c1426f.m3116i());
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
        if (i9 < 0 || i9 > c1426f.m3116i()) {
            StringBuilder m16470x2 = AbstractC10303E.m16470x("end (", i9, ") offset is outside of text region ");
            m16470x2.append(c1426f.m3116i());
            throw new IndexOutOfBoundsException(m16470x2.toString());
        }
        if (i8 > i9) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, i9, "Do not set reversed range: ", " > "));
        }
        m8686n(i8);
        m8685m(i9);
    }

    /* renamed from: m */
    public void m8685m(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.f20935c = i8;
    }

    /* renamed from: n */
    public void m8686n(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.f20934b = i8;
    }

    public String toString() {
        switch (this.f20933a) {
            case 0:
                return ((C1426f) this.f20938f).toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5197k(int i8, byte b8) {
        this(16);
        this.f20933a = i8;
        switch (i8) {
            case 4:
                break;
            default:
                break;
        }
    }

    public C5197k(int i8) {
        this.f20933a = 1;
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= 1073741824);
        i8 = i8 == 0 ? 1 : i8;
        i8 = Integer.bitCount(i8) != 1 ? Integer.highestOneBit(i8 - 1) << 1 : i8;
        this.f20934b = 0;
        this.f20935c = -1;
        this.f20936d = 0;
        this.f20938f = new long[i8];
        this.f20937e = i8 - 1;
    }

    public C5197k(int i8, int i9, int i10, int i11, int i12, byte[] bArr) {
        this.f20933a = 3;
        this.f20934b = i9;
        this.f20935c = i10;
        this.f20936d = i11;
        this.f20937e = i12;
        this.f20938f = bArr;
    }

    public C5197k(C5723d c5723d) {
        this.f20933a = 2;
        C5642y c5642y = c5723d.f22680o;
        this.f20938f = c5642y;
        c5642y.m9408N(12);
        this.f20935c = c5642y.m9400F() & 255;
        this.f20934b = c5642y.m9400F();
    }
}
