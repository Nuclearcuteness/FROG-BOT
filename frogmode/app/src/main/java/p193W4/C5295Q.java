package p193W4;

import p195W6.AbstractC5444k;
import p320k5.EnumC9266d8;

/* renamed from: W4.Q */
/* loaded from: classes3.dex */
public final class C5295Q {

    /* renamed from: a */
    public final boolean f21428a;

    /* renamed from: b */
    public final int f21429b;

    /* renamed from: c */
    public final String f21430c;

    /* renamed from: d */
    public final EnumC9266d8 f21431d;

    public C5295Q(boolean z8, int i8, String str, EnumC9266d8 enumC9266d8, int i9) {
        i8 = (i9 & 2) != 0 ? 0 : i8;
        str = (i9 & 4) != 0 ? null : str;
        enumC9266d8 = (i9 & 8) != 0 ? null : enumC9266d8;
        this.f21428a = z8;
        this.f21429b = i8;
        this.f21430c = str;
        this.f21431d = enumC9266d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5295Q)) {
            return false;
        }
        C5295Q c5295q = (C5295Q) obj;
        return this.f21428a == c5295q.f21428a && this.f21429b == c5295q.f21429b && AbstractC5444k.m9023c(this.f21430c, c5295q.f21430c) && this.f21431d == c5295q.f21431d;
    }

    public final int hashCode() {
        int i8 = (((this.f21428a ? 1231 : 1237) * 31) + this.f21429b) * 31;
        String str = this.f21430c;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        EnumC9266d8 enumC9266d8 = this.f21431d;
        return hashCode + (enumC9266d8 != null ? enumC9266d8.hashCode() : 0);
    }

    public final String toString() {
        return "MangaReaderProbe(readable=" + this.f21428a + ", pageCount=" + this.f21429b + ", chapterUrl=" + this.f21430c + ", issue=" + this.f21431d + ")";
    }
}
