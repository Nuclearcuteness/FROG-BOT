package p172U1;

import java.util.Arrays;
import p008B.AbstractC0203L;
import p072I2.C1731c;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p349o.AbstractC10303E;

/* renamed from: U1.h */
/* loaded from: classes3.dex */
public final class C4689h {

    /* renamed from: h */
    public static final C4689h f18339h = new C4689h(1, 2, 3, -1, -1, null);

    /* renamed from: i */
    public static final C4689h f18340i = new C4689h(1, 1, 2, -1, -1, null);

    /* renamed from: j */
    public static final String f18341j;

    /* renamed from: k */
    public static final String f18342k;

    /* renamed from: l */
    public static final String f18343l;

    /* renamed from: m */
    public static final String f18344m;

    /* renamed from: n */
    public static final String f18345n;

    /* renamed from: o */
    public static final String f18346o;

    /* renamed from: a */
    public final int f18347a;

    /* renamed from: b */
    public final int f18348b;

    /* renamed from: c */
    public final int f18349c;

    /* renamed from: d */
    public final byte[] f18350d;

    /* renamed from: e */
    public final int f18351e;

    /* renamed from: f */
    public final int f18352f;

    /* renamed from: g */
    public int f18353g;

    static {
        String str = AbstractC5617G.f22445a;
        f18341j = Integer.toString(0, 36);
        f18342k = Integer.toString(1, 36);
        f18343l = Integer.toString(2, 36);
        f18344m = Integer.toString(3, 36);
        f18345n = Integer.toString(4, 36);
        f18346o = Integer.toString(5, 36);
    }

    public C4689h(int i8, int i9, int i10, int i11, int i12, byte[] bArr) {
        this.f18347a = i8;
        this.f18348b = i9;
        this.f18349c = i10;
        this.f18350d = bArr;
        this.f18351e = i11;
        this.f18352f = i12;
    }

    /* renamed from: b */
    public static String m7769b(int i8) {
        return i8 != -1 ? i8 != 1 ? i8 != 2 ? AbstractC10303E.m16467u(i8, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range";
    }

    /* renamed from: c */
    public static String m7770c(int i8) {
        return i8 != -1 ? i8 != 6 ? i8 != 1 ? i8 != 2 ? AbstractC10303E.m16467u(i8, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    /* renamed from: d */
    public static String m7771d(int i8) {
        return i8 != -1 ? i8 != 10 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 6 ? i8 != 7 ? AbstractC10303E.m16467u(i8, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    /* renamed from: f */
    public static boolean m7772f(C4689h c4689h) {
        if (c4689h == null) {
            return true;
        }
        int i8 = c4689h.f18347a;
        if (i8 != -1 && i8 != 1 && i8 != 2) {
            return false;
        }
        int i9 = c4689h.f18348b;
        if (i9 != -1 && i9 != 2) {
            return false;
        }
        int i10 = c4689h.f18349c;
        if ((i10 != -1 && i10 != 3) || c4689h.f18350d != null) {
            return false;
        }
        int i11 = c4689h.f18352f;
        if (i11 != -1 && i11 != 8) {
            return false;
        }
        int i12 = c4689h.f18351e;
        return i12 == -1 || i12 == 8;
    }

    /* renamed from: g */
    public static boolean m7773g(C4689h c4689h) {
        if (c4689h == null) {
            return false;
        }
        int i8 = c4689h.f18349c;
        return i8 == 7 || i8 == 6;
    }

    /* renamed from: h */
    public static int m7774h(int i8) {
        if (i8 == 1) {
            return 1;
        }
        if (i8 != 9) {
            return (i8 == 4 || i8 == 5 || i8 == 6 || i8 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* renamed from: i */
    public static int m7775i(int i8) {
        if (i8 == 1) {
            return 3;
        }
        if (i8 == 4) {
            return 10;
        }
        if (i8 == 13) {
            return 2;
        }
        if (i8 == 16) {
            return 6;
        }
        if (i8 != 18) {
            return (i8 == 6 || i8 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [byte[], java.io.Serializable] */
    /* renamed from: a */
    public final C1731c m7776a() {
        C1731c c1731c = new C1731c();
        c1731c.f6172a = this.f18347a;
        c1731c.f6173b = this.f18348b;
        c1731c.f6174c = this.f18349c;
        c1731c.f6177f = this.f18350d;
        c1731c.f6175d = this.f18351e;
        c1731c.f6176e = this.f18352f;
        return c1731c;
    }

    /* renamed from: e */
    public final boolean m7777e() {
        return (this.f18347a == -1 || this.f18348b == -1 || this.f18349c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4689h.class == obj.getClass()) {
            C4689h c4689h = (C4689h) obj;
            if (this.f18347a == c4689h.f18347a && this.f18348b == c4689h.f18348b && this.f18349c == c4689h.f18349c && Arrays.equals(this.f18350d, c4689h.f18350d) && this.f18351e == c4689h.f18351e && this.f18352f == c4689h.f18352f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f18353g == 0) {
            this.f18353g = ((((Arrays.hashCode(this.f18350d) + ((((((527 + this.f18347a) * 31) + this.f18348b) * 31) + this.f18349c) * 31)) * 31) + this.f18351e) * 31) + this.f18352f;
        }
        return this.f18353g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(m7770c(this.f18347a));
        sb.append(", ");
        sb.append(m7769b(this.f18348b));
        sb.append(", ");
        sb.append(m7771d(this.f18349c));
        sb.append(", ");
        sb.append(this.f18350d != null);
        sb.append(", ");
        int i8 = this.f18351e;
        sb.append(i8 != -1 ? AbstractC0203L.m511l(i8, "bit Luma") : "NA");
        sb.append(", ");
        int i9 = this.f18352f;
        return AbstractC5147m.m8448s(sb, i9 != -1 ? AbstractC0203L.m511l(i9, "bit Chroma") : "NA", ")");
    }
}
