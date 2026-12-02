package p411v3;

import p172U1.C4689h;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: v3.P */
/* loaded from: classes3.dex */
public final class C11480P {

    /* renamed from: a */
    public final long f48759a;

    /* renamed from: b */
    public final long f48760b;

    /* renamed from: c */
    public final int f48761c;

    /* renamed from: d */
    public final int f48762d;

    /* renamed from: e */
    public final int f48763e;

    /* renamed from: f */
    public final String f48764f;

    /* renamed from: g */
    public final String f48765g;

    /* renamed from: h */
    public final int f48766h;

    /* renamed from: i */
    public final C4689h f48767i;

    /* renamed from: j */
    public final int f48768j;

    /* renamed from: k */
    public final int f48769k;

    /* renamed from: l */
    public final int f48770l;

    /* renamed from: m */
    public final String f48771m;

    /* renamed from: n */
    public final String f48772n;

    /* renamed from: o */
    public final int f48773o;

    /* renamed from: p */
    public final C11478N f48774p;

    /* renamed from: q */
    public final C8354n0 f48775q;

    public C11480P(C8354n0 c8354n0, long j8, long j9, int i8, int i9, int i10, String str, String str2, int i11, C4689h c4689h, int i12, int i13, int i14, String str3, String str4, int i15, C11478N c11478n) {
        this.f48775q = c8354n0;
        this.f48759a = j8;
        this.f48760b = j9;
        this.f48761c = i8;
        this.f48762d = i9;
        this.f48763e = i10;
        this.f48764f = str;
        this.f48765g = str2;
        this.f48766h = i11;
        this.f48767i = c4689h;
        this.f48768j = i12;
        this.f48769k = i13;
        this.f48770l = i14;
        this.f48771m = str3;
        this.f48772n = str4;
        this.f48773o = i15;
        this.f48774p = c11478n;
        m18736a(str2, i15, c8354n0, 1);
        m18736a(str4, i15, c8354n0, 2);
    }

    /* renamed from: a */
    public static void m18736a(String str, int i8, AbstractC8318Q abstractC8318Q, int i9) {
        if (str == null || i8 == 1) {
            return;
        }
        int size = abstractC8318Q.size();
        char c6 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = abstractC8318Q.get(i10);
            i10++;
            C11479O c11479o = (C11479O) obj;
            if ((i9 == 1 ? c11479o.f48757d : c11479o.f48758e) == null) {
                if (c6 == 1) {
                    return;
                } else {
                    c6 = 2;
                }
            } else if (c6 == 2) {
                return;
            } else {
                c6 = 1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11480P)) {
            return false;
        }
        C11480P c11480p = (C11480P) obj;
        return Objects.equals(this.f48775q, c11480p.f48775q) && this.f48759a == c11480p.f48759a && this.f48760b == c11480p.f48760b && this.f48761c == c11480p.f48761c && this.f48762d == c11480p.f48762d && this.f48763e == c11480p.f48763e && Objects.equals(this.f48764f, c11480p.f48764f) && Objects.equals(this.f48765g, c11480p.f48765g) && this.f48766h == c11480p.f48766h && Objects.equals(this.f48767i, c11480p.f48767i) && this.f48768j == c11480p.f48768j && this.f48769k == c11480p.f48769k && this.f48770l == c11480p.f48770l && Objects.equals(this.f48771m, c11480p.f48771m) && Objects.equals(this.f48772n, c11480p.f48772n) && this.f48773o == c11480p.f48773o && Objects.equals(this.f48774p, c11480p.f48774p);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f48774p) + ((((Objects.hashCode(this.f48772n) + ((Objects.hashCode(this.f48771m) + ((((((((Objects.hashCode(this.f48767i) + ((((Objects.hashCode(this.f48765g) + ((Objects.hashCode(this.f48764f) + (((((((((((Objects.hashCode(this.f48775q) * 31) + ((int) this.f48759a)) * 31) + ((int) this.f48760b)) * 31) + this.f48761c) * 31) + this.f48762d) * 31) + this.f48763e) * 31)) * 31)) * 31) + this.f48766h) * 31)) * 31) + this.f48768j) * 31) + this.f48769k) * 31) + this.f48770l) * 31)) * 31)) * 31) + this.f48773o) * 31);
    }
}
