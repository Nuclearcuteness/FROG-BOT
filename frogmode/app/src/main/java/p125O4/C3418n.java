package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.n */
/* loaded from: classes3.dex */
public final class C3418n {

    /* renamed from: a */
    public final String f12348a;

    /* renamed from: b */
    public final int f12349b;

    /* renamed from: c */
    public final int f12350c;

    /* renamed from: d */
    public final int f12351d;

    /* renamed from: e */
    public final String f12352e;

    /* renamed from: f */
    public final EnumC3413m f12353f;

    public C3418n(String str, int i8, int i9, int i10, String str2, EnumC3413m enumC3413m) {
        AbstractC5444k.m9028h(str, "seriesTitle");
        this.f12348a = str;
        this.f12349b = i8;
        this.f12350c = i9;
        this.f12351d = i10;
        this.f12352e = str2;
        this.f12353f = enumC3413m;
    }

    /* renamed from: a */
    public static C3418n m6099a(C3418n c3418n, int i8, int i9, String str, EnumC3413m enumC3413m, int i10) {
        if ((i10 & 4) != 0) {
            i8 = c3418n.f12350c;
        }
        int i11 = i8;
        if ((i10 & 8) != 0) {
            i9 = c3418n.f12351d;
        }
        int i12 = i9;
        if ((i10 & 32) != 0) {
            enumC3413m = c3418n.f12353f;
        }
        EnumC3413m enumC3413m2 = enumC3413m;
        String str2 = c3418n.f12348a;
        AbstractC5444k.m9028h(str2, "seriesTitle");
        AbstractC5444k.m9028h(enumC3413m2, "outcome");
        return new C3418n(str2, c3418n.f12349b, i11, i12, str, enumC3413m2);
    }

    /* renamed from: b */
    public final String m6100b() {
        return this.f12352e;
    }

    /* renamed from: c */
    public final int m6101c() {
        return this.f12351d;
    }

    /* renamed from: d */
    public final EnumC3413m m6102d() {
        return this.f12353f;
    }

    /* renamed from: e */
    public final int m6103e() {
        return this.f12350c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3418n)) {
            return false;
        }
        C3418n c3418n = (C3418n) obj;
        return AbstractC5444k.m9023c(this.f12348a, c3418n.f12348a) && this.f12349b == c3418n.f12349b && this.f12350c == c3418n.f12350c && this.f12351d == c3418n.f12351d && AbstractC5444k.m9023c(this.f12352e, c3418n.f12352e) && this.f12353f == c3418n.f12353f;
    }

    /* renamed from: f */
    public final int m6104f() {
        return this.f12349b;
    }

    /* renamed from: g */
    public final boolean m6105g() {
        return this.f12353f == EnumC3413m.f12316m;
    }

    public final int hashCode() {
        int hashCode = ((((((this.f12348a.hashCode() * 31) + this.f12349b) * 31) + this.f12350c) * 31) + this.f12351d) * 31;
        String str = this.f12352e;
        return this.f12353f.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "BulkDownloadProgress(seriesTitle=" + this.f12348a + ", total=" + this.f12349b + ", queued=" + this.f12350c + ", failed=" + this.f12351d + ", current=" + this.f12352e + ", outcome=" + this.f12353f + ")";
    }

    public /* synthetic */ C3418n(String str, int i8) {
        this(str, i8, 0, 0, null, EnumC3413m.f12316m);
    }
}
