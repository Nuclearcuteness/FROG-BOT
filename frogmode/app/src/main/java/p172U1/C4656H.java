package p172U1;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p304j$.util.Objects;

/* renamed from: U1.H */
/* loaded from: classes3.dex */
public final class C4656H {

    /* renamed from: i */
    public static final String f18062i;

    /* renamed from: j */
    public static final String f18063j;

    /* renamed from: k */
    public static final String f18064k;

    /* renamed from: l */
    public static final String f18065l;

    /* renamed from: m */
    public static final String f18066m;

    /* renamed from: n */
    public static final String f18067n;

    /* renamed from: o */
    public static final String f18068o;

    /* renamed from: p */
    public static final String f18069p;

    /* renamed from: a */
    public final Uri f18070a;

    /* renamed from: b */
    public final String f18071b;

    /* renamed from: c */
    public final C4650E f18072c;

    /* renamed from: d */
    public final C4642A f18073d;

    /* renamed from: e */
    public final List f18074e;

    /* renamed from: f */
    public final String f18075f;

    /* renamed from: g */
    public final AbstractC8318Q f18076g;

    /* renamed from: h */
    public final long f18077h;

    static {
        String str = AbstractC5617G.f22445a;
        f18062i = Integer.toString(0, 36);
        f18063j = Integer.toString(1, 36);
        f18064k = Integer.toString(2, 36);
        f18065l = Integer.toString(3, 36);
        f18066m = Integer.toString(4, 36);
        f18067n = Integer.toString(5, 36);
        f18068o = Integer.toString(6, 36);
        f18069p = Integer.toString(7, 36);
    }

    public C4656H(Uri uri, String str, C4650E c4650e, C4642A c4642a, List list, String str2, AbstractC8318Q abstractC8318Q, long j8) {
        this.f18070a = uri;
        this.f18071b = AbstractC4668T.m7742q(str);
        this.f18072c = c4650e;
        this.f18073d = c4642a;
        this.f18074e = list;
        this.f18075f = str2;
        this.f18076g = abstractC8318Q;
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        int i9 = 0;
        while (i8 < abstractC8318Q.size()) {
            C4659J c4659j = new C4659J(((C4661L) abstractC8318Q.get(i8)).m7712a());
            int i10 = i9 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i9] = c4659j;
            i8++;
            i9 = i10;
        }
        AbstractC8318Q.m13920n(i9, objArr);
        this.f18077h = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4656H)) {
            return false;
        }
        C4656H c4656h = (C4656H) obj;
        if (!this.f18070a.equals(c4656h.f18070a) || !Objects.equals(this.f18071b, c4656h.f18071b) || !Objects.equals(this.f18072c, c4656h.f18072c) || !Objects.equals(this.f18073d, c4656h.f18073d) || !this.f18074e.equals(c4656h.f18074e) || !Objects.equals(this.f18075f, c4656h.f18075f)) {
            return false;
        }
        AbstractC8318Q abstractC8318Q = this.f18076g;
        abstractC8318Q.getClass();
        return AbstractC8367u.m13983l(abstractC8318Q, c4656h.f18076g) && this.f18077h == c4656h.f18077h;
    }

    public final int hashCode() {
        int hashCode = this.f18070a.hashCode() * 31;
        String str = this.f18071b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        C4650E c4650e = this.f18072c;
        int hashCode3 = (hashCode2 + (c4650e == null ? 0 : c4650e.hashCode())) * 31;
        C4642A c4642a = this.f18073d;
        int hashCode4 = (this.f18074e.hashCode() + ((hashCode3 + (c4642a == null ? 0 : c4642a.hashCode())) * 31)) * 31;
        return (int) (((this.f18076g.hashCode() + ((hashCode4 + (this.f18075f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.f18077h);
    }
}
