package p172U1;

import java.util.Arrays;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: U1.w0 */
/* loaded from: classes3.dex */
public final class C4720w0 {

    /* renamed from: f */
    public static final String f18693f;

    /* renamed from: g */
    public static final String f18694g;

    /* renamed from: h */
    public static final String f18695h;

    /* renamed from: i */
    public static final String f18696i;

    /* renamed from: a */
    public final int f18697a;

    /* renamed from: b */
    public final C4708q0 f18698b;

    /* renamed from: c */
    public final boolean f18699c;

    /* renamed from: d */
    public final int[] f18700d;

    /* renamed from: e */
    public final boolean[] f18701e;

    static {
        String str = AbstractC5617G.f22445a;
        f18693f = Integer.toString(0, 36);
        f18694g = Integer.toString(1, 36);
        f18695h = Integer.toString(3, 36);
        f18696i = Integer.toString(4, 36);
    }

    public C4720w0(C4708q0 c4708q0, boolean z8, int[] iArr, boolean[] zArr) {
        int i8 = c4708q0.f18449a;
        this.f18697a = i8;
        boolean z9 = false;
        AbstractC3489c.m6489z(i8 == iArr.length && i8 == zArr.length);
        this.f18698b = c4708q0;
        if (z8 && i8 > 1) {
            z9 = true;
        }
        this.f18699c = z9;
        this.f18700d = (int[]) iArr.clone();
        this.f18701e = (boolean[]) zArr.clone();
    }

    /* renamed from: a */
    public final C4711s m7818a(int i8) {
        return this.f18698b.f18452d[i8];
    }

    /* renamed from: b */
    public final boolean m7819b() {
        for (boolean z8 : this.f18701e) {
            if (z8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m7820c() {
        for (int i8 = 0; i8 < this.f18700d.length; i8++) {
            if (m7821d(i8, false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m7821d(int i8, boolean z8) {
        int i9 = this.f18700d[i8];
        if (i9 != 4) {
            return z8 && i9 == 3;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4720w0.class == obj.getClass()) {
            C4720w0 c4720w0 = (C4720w0) obj;
            if (this.f18699c == c4720w0.f18699c && this.f18698b.equals(c4720w0.f18698b) && Arrays.equals(this.f18700d, c4720w0.f18700d) && Arrays.equals(this.f18701e, c4720w0.f18701e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f18701e) + ((Arrays.hashCode(this.f18700d) + (((this.f18698b.hashCode() * 31) + (this.f18699c ? 1 : 0)) * 31)) * 31);
    }
}
