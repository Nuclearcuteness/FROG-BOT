package p172U1;

import android.net.Uri;
import java.util.Arrays;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: U1.a */
/* loaded from: classes3.dex */
public final class C4675a {

    /* renamed from: l */
    public static final String f18263l;

    /* renamed from: m */
    public static final String f18264m;

    /* renamed from: n */
    public static final String f18265n;

    /* renamed from: o */
    public static final String f18266o;

    /* renamed from: p */
    public static final String f18267p;

    /* renamed from: q */
    public static final String f18268q;

    /* renamed from: r */
    public static final String f18269r;

    /* renamed from: s */
    public static final String f18270s;

    /* renamed from: t */
    public static final String f18271t;

    /* renamed from: u */
    public static final String f18272u;

    /* renamed from: v */
    public static final String f18273v;

    /* renamed from: a */
    public final long f18274a;

    /* renamed from: b */
    public final int f18275b;

    /* renamed from: c */
    public final int f18276c;

    /* renamed from: d */
    public final Uri[] f18277d;

    /* renamed from: e */
    public final C4662M[] f18278e;

    /* renamed from: f */
    public final int[] f18279f;

    /* renamed from: g */
    public final long[] f18280g;

    /* renamed from: h */
    public final String[] f18281h;

    /* renamed from: i */
    public final long f18282i;

    /* renamed from: j */
    public final boolean f18283j;

    /* renamed from: k */
    public final boolean f18284k;

    static {
        String str = AbstractC5617G.f22445a;
        f18263l = Integer.toString(0, 36);
        f18264m = Integer.toString(1, 36);
        f18265n = Integer.toString(2, 36);
        f18266o = Integer.toString(3, 36);
        f18267p = Integer.toString(4, 36);
        f18268q = Integer.toString(5, 36);
        f18269r = Integer.toString(6, 36);
        f18270s = Integer.toString(7, 36);
        f18271t = Integer.toString(8, 36);
        f18272u = Integer.toString(9, 36);
        f18273v = Integer.toString(10, 36);
    }

    public C4675a(long j8, int i8, int i9, int[] iArr, C4662M[] c4662mArr, long[] jArr, long j9, boolean z8, String[] strArr, boolean z9) {
        Uri uri;
        int i10 = 0;
        AbstractC3489c.m6489z(iArr.length == c4662mArr.length);
        this.f18274a = j8;
        this.f18275b = i8;
        this.f18276c = i9;
        this.f18279f = iArr;
        this.f18278e = c4662mArr;
        this.f18280g = jArr;
        this.f18282i = j9;
        this.f18283j = z8;
        this.f18277d = new Uri[c4662mArr.length];
        while (true) {
            Uri[] uriArr = this.f18277d;
            if (i10 >= uriArr.length) {
                this.f18281h = strArr;
                this.f18284k = z9;
                return;
            }
            C4662M c4662m = c4662mArr[i10];
            if (c4662m == null) {
                uri = null;
            } else {
                C4656H c4656h = c4662m.f18121b;
                c4656h.getClass();
                uri = c4656h.f18070a;
            }
            uriArr[i10] = uri;
            i10++;
        }
    }

    /* renamed from: a */
    public final int m7753a(int i8) {
        int i9;
        int i10 = i8 + 1;
        while (true) {
            int[] iArr = this.f18279f;
            if (i10 >= iArr.length || this.f18283j || (i9 = iArr[i10]) == 0 || i9 == 1) {
                break;
            }
            i10++;
        }
        return i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4675a.class == obj.getClass()) {
            C4675a c4675a = (C4675a) obj;
            if (this.f18274a == c4675a.f18274a && this.f18275b == c4675a.f18275b && this.f18276c == c4675a.f18276c && Arrays.equals(this.f18278e, c4675a.f18278e) && Arrays.equals(this.f18279f, c4675a.f18279f) && Arrays.equals(this.f18280g, c4675a.f18280g) && this.f18282i == c4675a.f18282i && this.f18283j == c4675a.f18283j && Arrays.equals(this.f18281h, c4675a.f18281h) && this.f18284k == c4675a.f18284k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = ((this.f18275b * 31) + this.f18276c) * 31;
        long j8 = this.f18274a;
        int hashCode = (Arrays.hashCode(this.f18280g) + ((Arrays.hashCode(this.f18279f) + ((Arrays.hashCode(this.f18278e) + ((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31)) * 31)) * 31)) * 31;
        long j9 = this.f18282i;
        return ((((((hashCode + ((int) ((j9 >>> 32) ^ j9))) * 31) + (this.f18283j ? 1 : 0)) * 31) + Arrays.hashCode(this.f18281h)) * 31) + (this.f18284k ? 1 : 0);
    }
}
