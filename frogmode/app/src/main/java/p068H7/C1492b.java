package p068H7;

import p100L4.C2792A;
import p136P7.C3591m;
import p195W6.AbstractC5444k;

/* renamed from: H7.b */
/* loaded from: classes.dex */
public final class C1492b {

    /* renamed from: d */
    public static final C3591m f5222d;

    /* renamed from: e */
    public static final C3591m f5223e;

    /* renamed from: f */
    public static final C3591m f5224f;

    /* renamed from: g */
    public static final C3591m f5225g;

    /* renamed from: h */
    public static final C3591m f5226h;

    /* renamed from: i */
    public static final C3591m f5227i;

    /* renamed from: a */
    public final C3591m f5228a;

    /* renamed from: b */
    public final C3591m f5229b;

    /* renamed from: c */
    public final int f5230c;

    static {
        C3591m c3591m = C3591m.f12992p;
        f5222d = C2792A.m5107l(":");
        f5223e = C2792A.m5107l(":status");
        f5224f = C2792A.m5107l(":method");
        f5225g = C2792A.m5107l(":path");
        f5226h = C2792A.m5107l(":scheme");
        f5227i = C2792A.m5107l(":authority");
    }

    public C1492b(C3591m c3591m, C3591m c3591m2) {
        AbstractC5444k.m9028h(c3591m, "name");
        AbstractC5444k.m9028h(c3591m2, "value");
        this.f5228a = c3591m;
        this.f5229b = c3591m2;
        this.f5230c = c3591m2.mo6594e() + c3591m.mo6594e() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1492b)) {
            return false;
        }
        C1492b c1492b = (C1492b) obj;
        return AbstractC5444k.m9023c(this.f5228a, c1492b.f5228a) && AbstractC5444k.m9023c(this.f5229b, c1492b.f5229b);
    }

    public final int hashCode() {
        return this.f5229b.hashCode() + (this.f5228a.hashCode() * 31);
    }

    public final String toString() {
        return this.f5228a.m6679s() + ": " + this.f5229b.m6679s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1492b(String str, String str2) {
        this(C2792A.m5107l(str), C2792A.m5107l(str2));
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "value");
        C3591m c3591m = C3591m.f12992p;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1492b(C3591m c3591m, String str) {
        this(c3591m, C2792A.m5107l(str));
        AbstractC5444k.m9028h(c3591m, "name");
        AbstractC5444k.m9028h(str, "value");
        C3591m c3591m2 = C3591m.f12992p;
    }
}
