package p172U1;

import p112N.C3139m;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.k */
/* loaded from: classes3.dex */
public final class C4695k {

    /* renamed from: e */
    public static final C4695k f18371e = new C3139m(0).m5531c();

    /* renamed from: f */
    public static final String f18372f;

    /* renamed from: g */
    public static final String f18373g;

    /* renamed from: h */
    public static final String f18374h;

    /* renamed from: i */
    public static final String f18375i;

    /* renamed from: a */
    public final int f18376a;

    /* renamed from: b */
    public final int f18377b;

    /* renamed from: c */
    public final int f18378c;

    /* renamed from: d */
    public final String f18379d;

    static {
        String str = AbstractC5617G.f22445a;
        f18372f = Integer.toString(0, 36);
        f18373g = Integer.toString(1, 36);
        f18374h = Integer.toString(2, 36);
        f18375i = Integer.toString(3, 36);
    }

    public C4695k(C3139m c3139m) {
        this.f18376a = c3139m.f11241b;
        this.f18377b = c3139m.f11242c;
        this.f18378c = c3139m.f11243d;
        this.f18379d = (String) c3139m.f11244e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4695k)) {
            return false;
        }
        C4695k c4695k = (C4695k) obj;
        return this.f18376a == c4695k.f18376a && this.f18377b == c4695k.f18377b && this.f18378c == c4695k.f18378c && Objects.equals(this.f18379d, c4695k.f18379d);
    }

    public final int hashCode() {
        int i8 = (((((527 + this.f18376a) * 31) + this.f18377b) * 31) + this.f18378c) * 31;
        String str = this.f18379d;
        return i8 + (str == null ? 0 : str.hashCode());
    }
}
