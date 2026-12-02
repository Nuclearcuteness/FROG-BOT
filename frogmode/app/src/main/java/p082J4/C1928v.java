package p082J4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p414v7.AbstractC11572P;

/* renamed from: J4.v */
/* loaded from: classes.dex */
public final class C1928v {
    public static final C1927u Companion = new C1927u();

    /* renamed from: a */
    public final String f6959a;

    /* renamed from: b */
    public final int f6960b;

    /* renamed from: c */
    public final int f6961c;

    /* renamed from: d */
    public final String f6962d;

    /* renamed from: e */
    public final long f6963e;

    /* renamed from: f */
    public final String f6964f;

    public /* synthetic */ C1928v(int i8, String str, int i9, int i10, String str2, long j8, String str3) {
        if (31 != (i8 & 31)) {
            AbstractC11572P.m18854e(i8, 31, C1926t.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6959a = str;
        this.f6960b = i9;
        this.f6961c = i10;
        this.f6962d = str2;
        this.f6963e = j8;
        if ((i8 & 32) == 0) {
            this.f6964f = null;
        } else {
            this.f6964f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1928v)) {
            return false;
        }
        C1928v c1928v = (C1928v) obj;
        return AbstractC5444k.m9023c(this.f6959a, c1928v.f6959a) && this.f6960b == c1928v.f6960b && this.f6961c == c1928v.f6961c && AbstractC5444k.m9023c(this.f6962d, c1928v.f6962d) && this.f6963e == c1928v.f6963e && AbstractC5444k.m9023c(this.f6964f, c1928v.f6964f);
    }

    public final int hashCode() {
        int m12518l = (AbstractC7166j.m12518l(this.f6963e) + AbstractC0203L.m503d(((((this.f6959a.hashCode() * 31) + this.f6960b) * 31) + this.f6961c) * 31, 31, this.f6962d)) * 31;
        String str = this.f6964f;
        return m12518l + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScheduledReminder(id=");
        sb.append(this.f6959a);
        sb.append(", mediaId=");
        sb.append(this.f6960b);
        sb.append(", episode=");
        sb.append(this.f6961c);
        sb.append(", title=");
        sb.append(this.f6962d);
        sb.append(", airingAt=");
        sb.append(this.f6963e);
        sb.append(", cover=");
        return AbstractC5147m.m8448s(sb, this.f6964f, ")");
    }

    public C1928v(String str, int i8, int i9, String str2, long j8, String str3) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "title");
        this.f6959a = str;
        this.f6960b = i8;
        this.f6961c = i9;
        this.f6962d = str2;
        this.f6963e = j8;
        this.f6964f = str3;
    }
}
