package p082J4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p414v7.AbstractC11572P;

/* renamed from: J4.o */
/* loaded from: classes.dex */
public final class C1921o {
    public static final C1920n Companion = new C1920n();

    /* renamed from: a */
    public final String f6938a;

    /* renamed from: b */
    public final int f6939b;

    /* renamed from: c */
    public final int f6940c;

    /* renamed from: d */
    public final String f6941d;

    /* renamed from: e */
    public final long f6942e;

    /* renamed from: f */
    public final String f6943f;

    public /* synthetic */ C1921o(int i8, String str, int i9, int i10, String str2, long j8, String str3) {
        if (31 != (i8 & 31)) {
            AbstractC11572P.m18854e(i8, 31, C1919m.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6938a = str;
        this.f6939b = i9;
        this.f6940c = i10;
        this.f6941d = str2;
        this.f6942e = j8;
        if ((i8 & 32) == 0) {
            this.f6943f = null;
        } else {
            this.f6943f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1921o)) {
            return false;
        }
        C1921o c1921o = (C1921o) obj;
        return AbstractC5444k.m9023c(this.f6938a, c1921o.f6938a) && this.f6939b == c1921o.f6939b && this.f6940c == c1921o.f6940c && AbstractC5444k.m9023c(this.f6941d, c1921o.f6941d) && this.f6942e == c1921o.f6942e && AbstractC5444k.m9023c(this.f6943f, c1921o.f6943f);
    }

    public final int hashCode() {
        int m12518l = (AbstractC7166j.m12518l(this.f6942e) + AbstractC0203L.m503d(((((this.f6938a.hashCode() * 31) + this.f6939b) * 31) + this.f6940c) * 31, 31, this.f6941d)) * 31;
        String str = this.f6943f;
        return m12518l + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReleaseAlarm(id=");
        sb.append(this.f6938a);
        sb.append(", mediaId=");
        sb.append(this.f6939b);
        sb.append(", episode=");
        sb.append(this.f6940c);
        sb.append(", title=");
        sb.append(this.f6941d);
        sb.append(", airingAt=");
        sb.append(this.f6942e);
        sb.append(", cover=");
        return AbstractC5147m.m8448s(sb, this.f6943f, ")");
    }

    public C1921o(String str, int i8, int i9, String str2, long j8, String str3) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "title");
        this.f6938a = str;
        this.f6939b = i8;
        this.f6940c = i9;
        this.f6941d = str2;
        this.f6942e = j8;
        this.f6943f = str3;
    }
}
