package p172U1;

import android.os.Bundle;
import p008B.AbstractC0203L;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.d0 */
/* loaded from: classes3.dex */
public final class C4682d0 {

    /* renamed from: j */
    public static final String f18315j;

    /* renamed from: k */
    public static final String f18316k;

    /* renamed from: l */
    public static final String f18317l;

    /* renamed from: m */
    public static final String f18318m;

    /* renamed from: n */
    public static final String f18319n;

    /* renamed from: o */
    public static final String f18320o;

    /* renamed from: p */
    public static final String f18321p;

    /* renamed from: a */
    public final Object f18322a;

    /* renamed from: b */
    public final int f18323b;

    /* renamed from: c */
    public final C4662M f18324c;

    /* renamed from: d */
    public final Object f18325d;

    /* renamed from: e */
    public final int f18326e;

    /* renamed from: f */
    public final long f18327f;

    /* renamed from: g */
    public final long f18328g;

    /* renamed from: h */
    public final int f18329h;

    /* renamed from: i */
    public final int f18330i;

    static {
        String str = AbstractC5617G.f22445a;
        f18315j = Integer.toString(0, 36);
        f18316k = Integer.toString(1, 36);
        f18317l = Integer.toString(2, 36);
        f18318m = Integer.toString(3, 36);
        f18319n = Integer.toString(4, 36);
        f18320o = Integer.toString(5, 36);
        f18321p = Integer.toString(6, 36);
    }

    public C4682d0(Object obj, int i8, C4662M c4662m, Object obj2, int i9, long j8, long j9, int i10, int i11) {
        this.f18322a = obj;
        this.f18323b = i8;
        this.f18324c = c4662m;
        this.f18325d = obj2;
        this.f18326e = i9;
        this.f18327f = j8;
        this.f18328g = j9;
        this.f18329h = i10;
        this.f18330i = i11;
    }

    /* renamed from: c */
    public static C4682d0 m7763c(Bundle bundle) {
        int i8 = bundle.getInt(f18315j, 0);
        Bundle bundle2 = bundle.getBundle(f18316k);
        return new C4682d0(null, i8, bundle2 == null ? null : C4662M.m7713b(bundle2), null, bundle.getInt(f18317l, 0), bundle.getLong(f18318m, 0L), bundle.getLong(f18319n, 0L), bundle.getInt(f18320o, -1), bundle.getInt(f18321p, -1));
    }

    /* renamed from: a */
    public final boolean m7764a(C4682d0 c4682d0) {
        return this.f18323b == c4682d0.f18323b && this.f18326e == c4682d0.f18326e && this.f18327f == c4682d0.f18327f && this.f18328g == c4682d0.f18328g && this.f18329h == c4682d0.f18329h && this.f18330i == c4682d0.f18330i && Objects.equals(this.f18324c, c4682d0.f18324c);
    }

    /* renamed from: b */
    public final C4682d0 m7765b(boolean z8, boolean z9) {
        if (z8 && z9) {
            return this;
        }
        return new C4682d0(this.f18322a, z9 ? this.f18323b : 0, z8 ? this.f18324c : null, this.f18325d, z9 ? this.f18326e : 0, z8 ? this.f18327f : 0L, z8 ? this.f18328g : 0L, z8 ? this.f18329h : -1, z8 ? this.f18330i : -1);
    }

    /* renamed from: d */
    public final Bundle m7766d(int i8) {
        Bundle bundle = new Bundle();
        int i9 = this.f18323b;
        if (i8 < 3 || i9 != 0) {
            bundle.putInt(f18315j, i9);
        }
        C4662M c4662m = this.f18324c;
        if (c4662m != null) {
            bundle.putBundle(f18316k, c4662m.m7715c(false));
        }
        int i10 = this.f18326e;
        if (i8 < 3 || i10 != 0) {
            bundle.putInt(f18317l, i10);
        }
        long j8 = this.f18327f;
        if (i8 < 3 || j8 != 0) {
            bundle.putLong(f18318m, j8);
        }
        long j9 = this.f18328g;
        if (i8 < 3 || j9 != 0) {
            bundle.putLong(f18319n, j9);
        }
        int i11 = this.f18329h;
        if (i11 != -1) {
            bundle.putInt(f18320o, i11);
        }
        int i12 = this.f18330i;
        if (i12 != -1) {
            bundle.putInt(f18321p, i12);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4682d0.class == obj.getClass()) {
            C4682d0 c4682d0 = (C4682d0) obj;
            if (m7764a(c4682d0) && Objects.equals(this.f18322a, c4682d0.f18322a) && Objects.equals(this.f18325d, c4682d0.f18325d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f18322a, Integer.valueOf(this.f18323b), this.f18324c, this.f18325d, Integer.valueOf(this.f18326e), Long.valueOf(this.f18327f), Long.valueOf(this.f18328g), Integer.valueOf(this.f18329h), Integer.valueOf(this.f18330i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.f18323b + ", period=" + this.f18326e + ", pos=" + this.f18327f;
        int i8 = this.f18329h;
        if (i8 == -1) {
            return str;
        }
        StringBuilder m518s = AbstractC0203L.m518s(str, ", contentPos=");
        m518s.append(this.f18328g);
        m518s.append(", adGroup=");
        m518s.append(i8);
        m518s.append(", ad=");
        m518s.append(this.f18330i);
        return m518s.toString();
    }
}
